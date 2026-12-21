package com.example.data.ai

import android.util.Log
import com.example.data.catalog.UniversityDirectory
import com.example.data.model.AdmissionRecord
import com.example.data.model.University
import com.example.util.VietnameseSearch
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject

private const val TAG = "AdmissionAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests",
    "deadline exceeded",
)

class AdmissionAiService {

    private val itemSchema = Schema.obj(
        properties = mapOf(
            "uniCode" to Schema.string(description = "Mã trường tuyển sinh Việt Nam (VD: QSB, TCT, DVT, BKA)"),
            "uniName" to Schema.string(description = "Tên đầy đủ của trường Đại học (KHÔNG phải Cao đẳng)"),
            "region" to Schema.enumeration(listOf("Nam", "Trung", "Bắc"), description = "Miền"),
            "province" to Schema.string(description = "Tỉnh hoặc thành phố"),
            "type" to Schema.string(description = "Công lập, Tư thục hoặc Quân đội / Công an"),
            "major" to Schema.string(description = "Tên ngành học chuẩn"),
            "combos" to Schema.array(
                items = Schema.string(),
                description = "Danh sách mã tổ hợp xét tuyển như A00, A01, B00, D01, X06",
            ),
            "score2024" to Schema.double(description = "Điểm chuẩn THPTQG 2024 thang 30, null nếu không rõ", nullable = true),
            "score2025" to Schema.double(description = "Điểm chuẩn THPTQG 2025 thang 30, null nếu không rõ", nullable = true),
            "score2026" to Schema.double(description = "Điểm chuẩn THPTQG 2026 thang 30, null nếu không rõ", nullable = true),
            "aiRisk" to Schema.enumeration(listOf("Thấp", "Trung bình", "Cao"), description = "Mức độ rủi ro ngành bị AI thay thế"),
            "aiReason" to Schema.string(description = "Lý do ngắn gọn 1 câu về mức rủi ro AI"),
            "employment" to Schema.string(description = "Tỉ lệ có việc làm nếu trường công bố, nếu không ghi 'Chưa công bố'"),
            "tuition" to Schema.string(description = "Học phí tham khảo theo năm hoặc 'Chưa công bố'"),
            "note" to Schema.string(description = "Ghi chú nguồn hoặc cách quy đổi thang 30"),
        ),
        optionalProperties = listOf("score2024", "score2025", "score2026", "aiReason", "note"),
    )

    private val responseSchemaObj = Schema.obj(
        properties = mapOf(
            "results" to Schema.array(
                items = itemSchema,
                description = "Danh sách ngành và trường đại học phù hợp (8 đến 16 kết quả)",
            ),
            "summary" to Schema.string(description = "Tóm tắt lời khuyên ngắn gọn 1-2 câu tiếng Việt cho thí sinh"),
        )
    )

    private fun buildConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = responseSchemaObj
        maxOutputTokens = 8192
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = buildConfig(ThinkingLevel.LOW),
        )
    }

    private val fallbackModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = buildConfig(ThinkingLevel.MINIMAL),
        )
    }

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_REGEX.containsMatchIn(msg) || TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
    }

    fun buildPrompt(
        majorQuery: String,
        targetScore: Double,
        region: String,
        uniType: String,
        selectedUni: University?,
        activeBlock: String,
        activeCombo: String,
    ): String {
        val majorText = majorQuery.trim().ifEmpty {
            if (selectedUni != null) "các ngành đào tạo chính" else "các ngành phù hợp với mức điểm"
        }
        val regionText = if (region == "ALL") "Tất cả 3 miền (Nam, Trung, Bắc)" else "Miền $region"
        val comboText = when {
            activeCombo.isNotBlank() -> "$activeCombo (${VietnameseSearch.getSubjectsForCombo(activeCombo)})"
            activeBlock.isNotBlank() -> "Khối $activeBlock"
            else -> "Mọi tổ hợp phù hợp (A, B, C, D, X, T)"
        }
        val scope = if (selectedUni != null) {
            "- TRƯỜNG CỤ THỂ: ${selectedUni.name} (mã ${selectedUni.code}, ${selectedUni.province}, Miền ${selectedUni.region}). Trả về 10–16 ngành bậc Đại học tiêu biểu của trường."
        } else {
            "- Khu vực: $regionText (CHỈ lấy trường ĐẠI HỌC / HỌC VIỆN, TUYỆT ĐỐI KHÔNG lấy Cao đẳng)\n- Loại hình: ${if (uniType == "ALL") "Công lập & Tư thục" else uniType}"
        }
        return """
            Bạn là chuyên gia tư vấn tuyển sinh Đại học Việt Nam (kỳ thi tốt nghiệp THPTQG thang điểm 30/30).
            Hãy cung cấp thông tin chính xác nhất bạn biết về điểm chuẩn 3 năm 2024, 2025, 2026 (quy đổi về thang 30/30).
            $scope
            - Ngành / từ khóa: $majorText
            - Điểm dự kiến của thí sinh: ${VietnameseSearch.formatScore(targetScore)} / 30
            - Khối / tổ hợp: $comboText
            Quy tắc trung thực bắt buộc:
            - KHÔNG tự bịa điểm chuẩn nếu bạn không chắc chắn (năm chưa có dữ liệu chính xác hãy để null và ghi rõ trong note).
            - Nếu điểm gốc thang 100 (như ĐGNL) thì quy đổi ×0.3 về thang 30 và ghi rõ nguồn trong "note".
            - "employment": Nếu không có số liệu trường công bố chính thức, ghi "Chưa công bố".
            - "tuition": Ghi mức học phí/năm ước tính hoặc "Hỗ trợ học phí (NĐ 116)" cho Sư phạm công lập, hoặc "Chưa công bố".
            - "aiRisk": Đánh giá theo 3 mức: "Thấp", "Trung bình", "Cao" kèm lý do 1 câu thực tế.
            - Tất cả văn bản bằng tiếng Việt rõ ràng, ngắn gọn.
        """.trimIndent()
    }

    suspend fun searchAdmissions(
        majorQuery: String,
        targetScore: Double,
        region: String,
        uniType: String,
        selectedUni: University?,
        activeBlock: String,
        activeCombo: String,
    ): Pair<List<AdmissionRecord>, String> {
        val prompt = buildPrompt(majorQuery, targetScore, region, uniType, selectedUni, activeBlock, activeCombo)
        val rawJson = runWithFallback { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                chunk.text?.let { buffer.append(it) }
            }
            buffer.toString()
        }
        if (rawJson.isBlank()) {
            throw IllegalStateException("AI không trả về dữ liệu. Vui lòng thử lại.")
        }
        val root = JSONObject(rawJson)
        val summary = root.optString("summary", "")
        val arr = root.optJSONArray("results") ?: JSONArray()
        val parsed = parseJsonArray(arr, origin = "ai")
        return parsed to summary
    }

    fun parsePastedJson(rawText: String): List<AdmissionRecord> {
        val trimmed = rawText.trim()
        val withoutFences = if (trimmed.contains("```")) {
            val startFence = trimmed.indexOf("```")
            val endFence = trimmed.lastIndexOf("```")
            if (endFence > startFence) {
                trimmed.substring(startFence + 3, endFence)
                    .removePrefix("json")
                    .removePrefix("JSON")
                    .trim()
            } else trimmed
        } else trimmed

        val arr = when {
            withoutFences.startsWith("[") -> JSONArray(withoutFences)
            withoutFences.startsWith("{") -> {
                val obj = JSONObject(withoutFences)
                obj.optJSONArray("results") ?: JSONArray().put(obj)
            }
            else -> {
                val a = withoutFences.indexOf("[")
                val b = withoutFences.lastIndexOf("]")
                if (a >= 0 && b > a) JSONArray(withoutFences.substring(a, b + 1))
                else throw IllegalArgumentException("Không tìm thấy mảng JSON hợp lệ.")
            }
        }
        return parseJsonArray(arr, origin = "ai")
    }

    private fun parseJsonArray(arr: JSONArray, origin: String): List<AdmissionRecord> {
        val list = mutableListOf<AdmissionRecord>()
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val code = obj.optString("uniCode", "N/A").uppercase().trim()
            val directoryUni = UniversityDirectory.findByCode(code)
            val combosList = mutableListOf<String>()
            when (val rawCombos = obj.opt("combos")) {
                is JSONArray -> {
                    for (j in 0 until rawCombos.length()) {
                        val c = rawCombos.optString(j).trim().uppercase()
                        if (c.isNotEmpty()) combosList.add(c)
                    }
                }
                is String -> {
                    rawCombos.split(",", ";", " ").map { it.trim().uppercase() }
                        .filter { it.isNotEmpty() }
                        .forEach { combosList.add(it) }
                }
            }
            val aiRiskRaw = obj.optString("aiRisk", "Trung bình").trim()
            val normalizedRisk = when {
                aiRiskRaw.equals("Thấp", true) -> "Thấp"
                aiRiskRaw.equals("Cao", true) -> "Cao"
                else -> "Trung bình"
            }
            val s24 = parseNullableDouble(obj, "score2024")
            val s25 = parseNullableDouble(obj, "score2025")
            val s26 = parseNullableDouble(obj, "score2026")
            list.add(
                AdmissionRecord(
                    id = -(System.currentTimeMillis() + i),
                    uniCode = code,
                    uniName = obj.optString("uniName", directoryUni?.name ?: code).trim(),
                    region = obj.optString("region", directoryUni?.region ?: "Nam").trim(),
                    province = obj.optString("province", directoryUni?.province ?: "—").trim(),
                    type = obj.optString("type", directoryUni?.type ?: "Đại học").trim(),
                    major = obj.optString("major", "Chưa rõ ngành").trim(),
                    combos = combosList.distinct(),
                    score2024 = s24,
                    score2025 = s25,
                    score2026 = s26,
                    aiRisk = normalizedRisk,
                    aiReason = obj.optString("aiReason", "").trim(),
                    employment = obj.optString("employment", "Chưa công bố").ifBlank { "Chưa công bố" },
                    tuition = obj.optString("tuition", "Chưa công bố").ifBlank { "Chưa công bố" },
                    note = obj.optString("note", "").trim(),
                    origin = origin,
                )
            )
        }
        return list
    }

    private fun parseNullableDouble(obj: JSONObject, key: String): Double? {
        if (obj.isNull(key)) return null
        val value = obj.opt(key) ?: return null
        return when (value) {
            is Number -> {
                val d = value.toDouble()
                if (d.isNaN() || d < 0) null else if (d > 30.5 && d <= 100.0) Math.round(d * 0.3 * 100.0) / 100.0 else d
            }
            is String -> VietnameseSearch.parseScore(value)
            else -> null
        }
    }
}
