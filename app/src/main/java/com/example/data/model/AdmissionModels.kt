package com.example.data.model

enum class AppTab(val label: String) {
    AI_SEARCH("AI Tra cứu"),
    MAJORS("Ngành"),
    UNIVERSITIES("226 Trường"),
    SAVED("Kho lưu"),
    BLOCKS("Tổ hợp"),
}

data class University(
    val code: String,
    val name: String,
    val region: String, // "Nam", "Trung", "Bắc"
    val province: String,
    val type: String, // "Công lập", "Tư thục", "Quân đội / Công an"
)

data class ComboGroup(
    val code: String, // "A", "B", "C", "D", "X", "T"
    val shortLabel: String,
    val title: String,
    val items: Map<String, String>,
)

data class MajorCategory(
    val name: String,
    val majors: List<String>,
)

data class AdmissionRecord(
    val id: Long = 0,
    val uniCode: String,
    val uniName: String,
    val region: String,
    val province: String,
    val type: String,
    val major: String,
    val combos: List<String>,
    val score2024: Double?,
    val score2025: Double?,
    val score2026: Double?,
    val aiRisk: String, // "Thấp", "Trung bình", "Cao"
    val aiReason: String = "",
    val employment: String = "Chưa công bố",
    val tuition: String = "Chưa công bố",
    val note: String = "",
    val origin: String = "verified", // "verified" or "ai"
)

enum class ScoreTier {
    SAFE,
    CONSIDER,
    REACH,
    UNKNOWN,
}

data class ScoreClassification(
    val tier: ScoreTier,
    val label: String,
    val delta: Double?,
)

sealed interface AiLookupState {
    data object Idle : AiLookupState
    data class Loading(val statusText: String) : AiLookupState
    data class Success(val count: Int, val note: String) : AiLookupState
    data class Error(val message: String) : AiLookupState
}
