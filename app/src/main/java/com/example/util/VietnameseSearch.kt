package com.example.util

import com.example.data.catalog.ComboDictionary
import com.example.data.model.AdmissionRecord
import com.example.data.model.ScoreClassification
import com.example.data.model.ScoreTier
import java.text.Normalizer
import java.util.Locale

object VietnameseSearch {
    private val diacriticRegex = Regex("\\p{InCombiningDiacriticalMarks}+")
    private val multiSpaceRegex = Regex("\\s+")
    private val numberRegex = Regex("\\d+(?:\\.\\d+)?")

    private val wordAliases = mapOf(
        "sp" to "su pham",
        "ly" to "vat ly",
        "li" to "vat ly",
        "van" to "ngu van",
        "su" to "lich su",
        "dia" to "dia ly",
        "hoa" to "hoa hoc",
        "sinh" to "sinh hoc",
        "toan" to "toan hoc",
        "cntt" to "cong nghe thong tin",
        "it" to "cong nghe thong tin",
        "ai" to "tri tue nhan tao",
        "khmt" to "khoa hoc may tinh",
        "ktpm" to "ky thuat phan mem",
        "dt" to "dong thap",
        "dthu" to "dong thap",
        "ctu" to "can tho",
        "dhct" to "can tho",
        "tvu" to "tra vinh",
        "vlute" to "vinh long",
        "uel" to "kinh te luat",
        "ueh" to "kinh te tp.hcm",
        "hcmus" to "khoa hoc tu nhien",
        "hcmut" to "bach khoa",
        "hcmue" to "su pham tp.hcm",
        "iuh" to "cong nghiep",
        "huit" to "cong thuong",
        "ufm" to "tai chinh marketing",
        "hub" to "ngan hang",
        "tdtu" to "ton duc thang",
        "sgu" to "sai gon",
        "rhm" to "rang ham mat",
        "qtkd" to "quan tri kinh doanh",
        "tmdt" to "thuong mai dien tu",
        "oto" to "o to",
        "hust" to "bach khoa ha noi",
        "neu" to "kinh te quoc dan",
        "ftu" to "ngoai thuong",
    )

    private val stopWords = setOf("dh", "dai", "hoc", "truong")

    fun normalize(input: String?): String {
        if (input.isNullOrBlank()) return ""
        val decomposed = Normalizer.normalize(input.lowercase(Locale.ROOT), Normalizer.Form.NFD)
        return diacriticRegex.replace(decomposed, "")
            .replace('đ', 'd')
            .replace(multiSpaceRegex, " ")
            .trim()
    }

    fun expandAliases(query: String): String {
        val norm = normalize(query)
        if (norm.isEmpty()) return ""
        return norm.split(" ").joinToString(" ") { token ->
            wordAliases[token] ?: token
        }
    }

    fun matchesAdmission(item: AdmissionRecord, rawQuery: String): Boolean {
        if (rawQuery.isBlank()) return true
        val haystack = normalize(
            "${item.major} ${item.uniName} ${item.uniCode} ${item.province} ${item.combos.joinToString(" ")}"
        )
        val q1 = normalize(rawQuery)
        val q2 = expandAliases(rawQuery)
        if (haystack.contains(q1) || haystack.contains(q2)) return true
        val tokens = q2.split(" ").filter { it.isNotEmpty() && it !in stopWords }.distinct()
        return tokens.isNotEmpty() && tokens.all { haystack.contains(it) }
    }

    fun matchesUniversity(
        name: String,
        code: String,
        province: String,
        rawQuery: String,
    ): Boolean {
        if (rawQuery.isBlank()) return true
        val haystack = normalize("$name $code $province")
        val q1 = normalize(rawQuery)
        val q2 = expandAliases(rawQuery)
        if (haystack.contains(q1) || haystack.contains(q2)) return true
        val tokens = q2.split(" ").filter { it.isNotEmpty() && it !in stopWords }.distinct()
        return tokens.isNotEmpty() && tokens.all { haystack.contains(it) }
    }

    fun formatScore(score: Double?): String {
        if (score == null || score.isNaN()) return "—"
        return String.format(Locale.US, "%.2f", score)
    }

    fun parseScore(raw: String?): Double? {
        if (raw.isNullOrBlank()) return null
        val lower = raw.lowercase(Locale.ROOT)
        if (lower.contains("chưa") || lower.contains("null") || lower == "—") return null
        val normalized = raw.replace(",", ".")
        val match = numberRegex.find(normalized)?.value ?: return null
        val value = match.toDoubleOrNull() ?: return null
        // Safeguard: convert 100-scale accidentally returned by text to 30-scale
        return if (value > 30.5 && value <= 100.0) {
            kotlin.math.round(value * 0.3 * 100.0) / 100.0
        } else if (value in 0.0..30.5) {
            value
        } else null
    }

    fun classifyScore(userScore: Double, benchmark: Double?): ScoreClassification {
        if (benchmark == null || benchmark.isNaN()) {
            return ScoreClassification(
                tier = ScoreTier.UNKNOWN,
                label = "Chưa có điểm 2026",
                delta = null,
            )
        }
        val delta = userScore - benchmark
        val sign = if (delta >= 0) "+" else ""
        val deltaText = String.format(Locale.US, "%s%.2f", sign, delta)
        return when {
            delta >= 0.5 -> ScoreClassification(ScoreTier.SAFE, "Đậu an toàn ($deltaText)", delta)
            delta >= -1.0 -> ScoreClassification(ScoreTier.CONSIDER, "Cân nhắc ($deltaText)", delta)
            else -> ScoreClassification(ScoreTier.REACH, "Thử sức ($deltaText)", delta)
        }
    }

    fun getSubjectsForCombo(comboCode: String): String = ComboDictionary.getSubjects(comboCode)
}
