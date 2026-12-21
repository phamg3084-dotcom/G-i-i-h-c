package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.AdmissionAiService
import com.example.data.catalog.UniversityDirectory
import com.example.data.local.AppDatabase
import com.example.data.model.AdmissionRecord
import com.example.data.model.AiLookupState
import com.example.data.model.AppTab
import com.example.data.repository.AdmissionRepository
import com.example.util.VietnameseSearch
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "AdmissionViewModel"

data class FilterState(
    val majorQuery: String = "",
    val targetScore: Double = 23.0,
    val region: String = "Nam", // default Southern universities
    val uniType: String = "ALL",
    val selectedUniCode: String = "",
    val activeBlock: String = "",
    val activeCombo: String = "",
)

data class DirectoryState(
    val region: String = "Nam",
    val query: String = "",
    val type: String = "",
)

data class MainUiState(
    val currentTab: AppTab = AppTab.AI_SEARCH,
    val filter: FilterState = FilterState(),
    val directory: DirectoryState = DirectoryState(),
    val majorCatalogQuery: String = "",
    val savedSearchQuery: String = "",
    val aiLookupState: AiLookupState = AiLookupState.Idle,
    val hasSearched: Boolean = false,
    val showingAiResults: Boolean = false,
    val aiResults: List<AdmissionRecord> = emptyList(),
    val aiSummary: String = "",
    val bannerMessage: String? = null,
    val bannerIsError: Boolean = false,
    val detailRecord: AdmissionRecord? = null,
    val comboTooltipCode: String? = null,
    val showPasteSheet: Boolean = false,
    val recordPendingDelete: AdmissionRecord? = null,
    val showResetConfirm: Boolean = false,
)

class AdmissionViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AdmissionRepository(
        AppDatabase.getInstance(application).admissionDao()
    )
    private val aiService = AdmissionAiService()

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    val savedDb: StateFlow<List<AdmissionRecord>> = repository.allAdmissions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val displayedRecords: StateFlow<List<AdmissionRecord>> = combine(
        savedDb,
        _uiState,
    ) { db, ui ->
        val rawList = if (ui.showingAiResults) {
            ui.aiResults
        } else {
            filterLocalDb(db, ui.filter)
        }
        val score = ui.filter.targetScore
        rawList.sortedBy { rec ->
            rec.score2026?.let { kotlin.math.abs(score - it) } ?: 99.0
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    private fun filterLocalDb(
        db: List<AdmissionRecord>,
        filter: FilterState,
    ): List<AdmissionRecord> {
        return db.filter { item ->
            if (filter.region != "ALL" && item.region != filter.region) return@filter false
            if (filter.uniType != "ALL" && item.type != filter.uniType) return@filter false
            if (filter.selectedUniCode.isNotEmpty() && !item.uniCode.equals(filter.selectedUniCode, true)) {
                return@filter false
            }
            if (!VietnameseSearch.matchesAdmission(item, filter.majorQuery)) return@filter false
            if (filter.activeCombo.isNotEmpty()) {
                if (item.combos.none { it.equals(filter.activeCombo, true) }) return@filter false
            } else if (filter.activeBlock.isNotEmpty()) {
                if (item.combos.none { it.startsWith(filter.activeBlock, true) }) return@filter false
            }
            true
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun updateMajorQuery(query: String) {
        _uiState.update {
            it.copy(
                filter = it.filter.copy(majorQuery = query),
                showingAiResults = false,
                hasSearched = false,
            )
        }
    }

    fun updateTargetScore(score: Double) {
        val clamped = score.coerceIn(0.0, 30.0)
        val rounded = kotlin.math.round(clamped * 20.0) / 20.0
        _uiState.update {
            it.copy(
                filter = it.filter.copy(targetScore = rounded),
                hasSearched = false,
            )
        }
    }

    fun updateRegion(region: String) {
        _uiState.update { state ->
            val currentUni = UniversityDirectory.findByCode(state.filter.selectedUniCode)
            val keepUni = region == "ALL" || currentUni?.region == region
            state.copy(
                filter = state.filter.copy(
                    region = region,
                    selectedUniCode = if (keepUni) state.filter.selectedUniCode else "",
                ),
                showingAiResults = false,
                hasSearched = false,
            )
        }
    }

    fun updateUniType(type: String) {
        _uiState.update {
            it.copy(
                filter = it.filter.copy(uniType = type),
                showingAiResults = false,
                hasSearched = false,
            )
        }
    }

    fun updateSelectedUni(code: String) {
        _uiState.update {
            it.copy(
                filter = it.filter.copy(selectedUniCode = code),
                showingAiResults = false,
                hasSearched = false,
            )
        }
    }

    fun selectBlock(blockCode: String) {
        _uiState.update {
            it.copy(
                filter = it.filter.copy(activeBlock = blockCode, activeCombo = ""),
                showingAiResults = false,
                hasSearched = false,
            )
        }
    }

    fun selectCombo(comboCode: String) {
        _uiState.update {
            it.copy(
                filter = it.filter.copy(activeCombo = comboCode),
                showingAiResults = false,
                hasSearched = false,
            )
        }
    }

    fun chooseBlockAndComboFromDictionary(blockCode: String, comboCode: String) {
        _uiState.update {
            it.copy(
                currentTab = AppTab.AI_SEARCH,
                filter = it.filter.copy(activeBlock = blockCode, activeCombo = comboCode),
                showingAiResults = false,
                hasSearched = false,
                bannerMessage = "Đã chọn tổ hợp $comboCode (${VietnameseSearch.getSubjectsForCombo(comboCode)}). Bấm \"AI Tra Cứu & Tư Vấn Ngay\" để xem kết quả.",
                bannerIsError = false,
            )
        }
    }

    fun pickMajorFromCatalog(major: String) {
        _uiState.update { state ->
            val nextFilter = state.filter.copy(majorQuery = major, selectedUniCode = "")
            val matches = filterLocalDb(savedDb.value, nextFilter).size
            state.copy(
                currentTab = AppTab.AI_SEARCH,
                filter = nextFilter,
                showingAiResults = false,
                hasSearched = true,
                bannerMessage = if (matches > 0) {
                    "Tìm thấy $matches kết quả cho ngành \"$major\" trong kho dữ liệu."
                } else {
                    "Chưa có sẵn điểm chuẩn ngành \"$major\" trong kho máy. Bấm \"AI Tra Cứu\" để tra ngay!"
                },
                bannerIsError = false,
            )
        }
    }

    fun viewUniversityInSearch(uniCode: String) {
        val uni = UniversityDirectory.findByCode(uniCode)
        _uiState.update {
            it.copy(
                currentTab = AppTab.AI_SEARCH,
                filter = it.filter.copy(
                    region = uni?.region ?: "ALL",
                    selectedUniCode = uniCode,
                    majorQuery = "",
                    activeBlock = "",
                    activeCombo = "",
                ),
                showingAiResults = false,
                hasSearched = true,
                bannerMessage = if (uni != null) "Đang xem dữ liệu đã lưu của ${uni.name} (${uni.code})." else null,
                bannerIsError = false,
            )
        }
    }

    fun aiLookupUniversity(uniCode: String) {
        val uni = UniversityDirectory.findByCode(uniCode) ?: return
        _uiState.update {
            it.copy(
                currentTab = AppTab.AI_SEARCH,
                filter = it.filter.copy(
                    region = uni.region,
                    selectedUniCode = uni.code,
                    majorQuery = "",
                ),
            )
        }
        runAiSearch(forcedUniCode = uni.code)
    }

    fun showLocalFilterResults() {
        _uiState.update {
            it.copy(
                showingAiResults = false,
                hasSearched = true,
                aiLookupState = AiLookupState.Idle,
                bannerMessage = "Đang lọc trong kho dữ liệu đã lưu trên máy.",
                bannerIsError = false,
            )
        }
    }

    fun buildCurrentPrompt(): String {
        val f = _uiState.value.filter
        val uni = UniversityDirectory.findByCode(f.selectedUniCode)
        return aiService.buildPrompt(
            majorQuery = f.majorQuery,
            targetScore = f.targetScore,
            region = f.region,
            uniType = f.uniType,
            selectedUni = uni,
            activeBlock = f.activeBlock,
            activeCombo = f.activeCombo,
        )
    }

    fun runAiSearch(forcedUniCode: String? = null) {
        val f = _uiState.value.filter
        val uni = UniversityDirectory.findByCode(forcedUniCode ?: f.selectedUniCode)
        viewModelScope.launch {
            val startedAt = System.currentTimeMillis()
            _uiState.update {
                it.copy(
                    aiLookupState = AiLookupState.Loading("AI đang tra cứu..."),
                    hasSearched = false,
                    bannerMessage = null,
                    bannerIsError = false,
                )
            }
            try {
                val (items, summary) = aiService.searchAdmissions(
                    majorQuery = if (forcedUniCode != null) "" else f.majorQuery,
                    targetScore = f.targetScore,
                    region = uni?.region ?: f.region,
                    uniType = f.uniType,
                    selectedUni = uni,
                    activeBlock = f.activeBlock,
                    activeCombo = f.activeCombo,
                )
                val elapsed = System.currentTimeMillis() - startedAt
                if (elapsed < 5_000L) {
                    delay(5_000L - elapsed)
                }
                _uiState.update {
                    it.copy(
                        aiLookupState = AiLookupState.Success(items.size, summary),
                        hasSearched = true,
                        showingAiResults = true,
                        aiResults = items,
                        aiSummary = summary,
                        bannerMessage = if (items.isNotEmpty()) {
                            "AI tìm thấy ${items.size} kết quả phù hợp!" + if (summary.isNotBlank()) " $summary" else ""
                        } else {
                            "AI không tìm thấy dữ liệu phù hợp cho bộ lọc này."
                        },
                        bannerIsError = false,
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI lookup timed out", e)
                val msg = "Yêu cầu AI quá thời gian chờ. Vui lòng thử lại."
                _uiState.update {
                    it.copy(
                        aiLookupState = AiLookupState.Error(msg),
                        bannerMessage = msg,
                        bannerIsError = true,
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI lookup failed", e)
                val msg = e.localizedMessage?.takeIf { it.isNotBlank() }
                    ?: "Không thể kết nối AI lúc này. Vui lòng thử lại."
                _uiState.update {
                    it.copy(
                        aiLookupState = AiLookupState.Error(msg),
                        bannerMessage = "Lỗi AI: $msg",
                        bannerIsError = true,
                    )
                }
            }
        }
    }

    fun parseAndShowPastedJson(rawText: String) {
        try {
            val items = aiService.parsePastedJson(rawText)
            if (items.isEmpty()) {
                _uiState.update {
                    it.copy(bannerMessage = "Không có bản ghi nào trong JSON.", bannerIsError = true)
                }
                return
            }
            _uiState.update {
                it.copy(
                    hasSearched = true,
                    showingAiResults = true,
                    aiResults = items,
                    aiSummary = "Dữ liệu vừa dán từ AI ngoài.",
                    showPasteSheet = false,
                    bannerMessage = "Đã phân tích ${items.size} ngành từ JSON!",
                    bannerIsError = false,
                )
            }
        } catch (e: Exception) {
            _uiState.update {
                it.copy(
                    bannerMessage = "JSON không hợp lệ: ${e.localizedMessage ?: "vui lòng kiểm tra định dạng"}",
                    bannerIsError = true,
                )
            }
        }
    }

    fun isAlreadySaved(record: AdmissionRecord): Boolean {
        val codeNorm = VietnameseSearch.normalize(record.uniCode)
        val majorNorm = VietnameseSearch.normalize(record.major)
        return savedDb.value.any {
            VietnameseSearch.normalize(it.uniCode) == codeNorm &&
                VietnameseSearch.normalize(it.major) == majorNorm
        }
    }

    fun saveRecord(record: AdmissionRecord) {
        viewModelScope.launch {
            repository.saveRecord(record)
            _uiState.update {
                it.copy(
                    bannerMessage = "Đã lưu \"${record.major}\" – ${record.uniName} vào kho máy!",
                    bannerIsError = false,
                )
            }
        }
    }

    fun saveAllAiResults() {
        val list = _uiState.value.aiResults
        if (list.isEmpty()) return
        val newOnes = list.filterNot { isAlreadySaved(it) }
        viewModelScope.launch {
            repository.saveRecords(newOnes)
            _uiState.update {
                it.copy(
                    bannerMessage = if (newOnes.isNotEmpty()) {
                        "Đã lưu thêm ${newOnes.size} ngành mới vào kho dữ liệu!"
                    } else {
                        "Tất cả kết quả đã có sẵn trong kho dữ liệu."
                    },
                    bannerIsError = false,
                )
            }
        }
    }

    fun confirmDeleteRecord(record: AdmissionRecord) {
        _uiState.update { it.copy(recordPendingDelete = record) }
    }

    fun dismissDeleteRecord() {
        _uiState.update { it.copy(recordPendingDelete = null) }
    }

    fun executeDeleteRecord() {
        val rec = _uiState.value.recordPendingDelete ?: return
        viewModelScope.launch {
            repository.deleteRecord(rec.id)
            _uiState.update {
                it.copy(
                    recordPendingDelete = null,
                    bannerMessage = "Đã xóa \"${rec.major}\" (${rec.uniCode}).",
                    bannerIsError = false,
                )
            }
        }
    }

    fun requestResetDb() {
        _uiState.update { it.copy(showResetConfirm = true) }
    }

    fun dismissResetDb() {
        _uiState.update { it.copy(showResetConfirm = false) }
    }

    fun executeResetDb() {
        viewModelScope.launch {
            repository.resetToDefault()
            _uiState.update {
                it.copy(
                    showResetConfirm = false,
                    showingAiResults = false,
                    bannerMessage = "Đã khôi phục kho dữ liệu gốc đã kiểm chứng.",
                    bannerIsError = false,
                )
            }
        }
    }

    fun updateDirectoryRegion(region: String) {
        _uiState.update { it.copy(directory = it.directory.copy(region = region)) }
    }

    fun updateDirectoryQuery(query: String) {
        _uiState.update { it.copy(directory = it.directory.copy(query = query)) }
    }

    fun updateDirectoryType(type: String) {
        _uiState.update { it.copy(directory = it.directory.copy(type = type)) }
    }

    fun updateMajorCatalogQuery(query: String) {
        _uiState.update { it.copy(majorCatalogQuery = query) }
    }

    fun updateSavedSearchQuery(query: String) {
        _uiState.update { it.copy(savedSearchQuery = query) }
    }

    fun openDetail(record: AdmissionRecord) {
        _uiState.update { it.copy(detailRecord = record) }
    }

    fun closeDetail() {
        _uiState.update { it.copy(detailRecord = null) }
    }

    fun showComboTooltip(comboCode: String) {
        _uiState.update { it.copy(comboTooltipCode = comboCode) }
    }

    fun dismissComboTooltip() {
        _uiState.update { it.copy(comboTooltipCode = null) }
    }

    fun setPasteSheetVisible(visible: Boolean) {
        _uiState.update { it.copy(showPasteSheet = visible) }
    }

    fun showBanner(message: String, isError: Boolean = false) {
        _uiState.update { it.copy(bannerMessage = message, bannerIsError = isError) }
    }

    fun dismissBanner() {
        _uiState.update { it.copy(bannerMessage = null) }
    }

    fun buildExportCsv(): String = repository.exportCsv(savedDb.value)
    fun buildExportJson(): String = repository.exportJson(savedDb.value)
}
