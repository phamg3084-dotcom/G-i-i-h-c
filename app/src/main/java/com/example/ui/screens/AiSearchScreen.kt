package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.ContentPaste
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.catalog.ComboDictionary
import com.example.data.catalog.MajorCatalog
import com.example.data.catalog.UniversityDirectory
import com.example.data.model.AdmissionRecord
import com.example.data.model.AiLookupState
import com.example.data.model.AppTab
import com.example.ui.components.AdmissionCard
import com.example.ui.components.ComboTagButton
import com.example.ui.components.CompactBadge
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.HeroBanner
import com.example.ui.components.StatusBanner
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalSemanticColors
import com.example.ui.viewmodel.AdmissionViewModel
import com.example.ui.viewmodel.MainUiState
import com.example.util.VietnameseSearch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AiSearchScreen(
    uiState: MainUiState,
    savedDb: List<AdmissionRecord>,
    displayedRecords: List<AdmissionRecord>,
    viewModel: AdmissionViewModel,
) {
    val context = LocalContext.current
    val sem = LocalSemanticColors.current
    val filter = uiState.filter
    val unisForRegion = remember(filter.region) { UniversityDirectory.filterByRegion(filter.region) }
    val savedCountByUni = remember(savedDb) { savedDb.groupingBy { it.uniCode }.eachCount() }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "hero") {
                HeroBanner(
                    totalUnis = UniversityDirectory.totalCount,
                    southUnis = UniversityDirectory.southCount,
                    totalMajors = MajorCatalog.allMajorNames.size,
                    savedRows = savedDb.size,
                )
            }

            item(key = "wizard") {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        // STEP 1: Major / School query
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            StepHeader(number = "1", title = "Chọn hoặc gõ ngành / trường")
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                OutlinedTextField(
                                    value = filter.majorQuery,
                                    onValueChange = viewModel::updateMajorQuery,
                                    placeholder = { Text("VD: Sư phạm lý, CNTT, Y khoa, Ô tô...") },
                                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                                    trailingIcon = {
                                        if (filter.majorQuery.isNotEmpty()) {
                                            IconButton(onClick = { viewModel.updateMajorQuery("") }) {
                                                Icon(Icons.Rounded.Clear, contentDescription = "Xóa từ khóa")
                                            }
                                        }
                                    },
                                    singleLine = true,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("major_query_input"),
                                )
                                OutlinedButton(
                                    onClick = { viewModel.selectTab(AppTab.MAJORS) },
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                                ) {
                                    Icon(Icons.Rounded.MenuBook, contentDescription = "Xem danh mục ngành", modifier = Modifier.size(18.dp))
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                MajorCatalog.quickMajors.forEach { major ->
                                    val selected = filter.majorQuery.equals(major, ignoreCase = true)
                                    FilterChip(
                                        selected = selected,
                                        onClick = {
                                            viewModel.updateMajorQuery(if (selected) "" else major)
                                        },
                                        label = {
                                            Text(
                                                text = major,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                        },
                                    )
                                }
                            }
                        }

                        // STEP 2: Target score slider (/30)
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                StepHeader(number = "2", title = "Điểm dự kiến (/30 THPTQG)")
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(10.dp),
                                ) {
                                    Text(
                                        text = "${VietnameseSearch.formatScore(filter.targetScore)} / 30",
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontWeight = FontWeight.Bold,
                                        ),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                            }
                            Slider(
                                value = filter.targetScore.toFloat().coerceIn(12f, 30f),
                                onValueChange = { viewModel.updateTargetScore(it.toDouble()) },
                                valueRange = 12f..30f,
                                modifier = Modifier.testTag("score_slider"),
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                LegendDot("Đậu an toàn", sem.safeFg)
                                LegendDot("Cân nhắc", sem.midFg)
                                LegendDot("Thử sức", sem.reachFg)
                            }
                        }

                        // STEP 3: Region, type, and university dropdown
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            StepHeader(number = "3", title = "Miền, loại hình & trường ĐH")
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                listOf(
                                    "Nam" to "Miền Nam (${UniversityDirectory.southCount})",
                                    "ALL" to "Cả 3 miền (${UniversityDirectory.totalCount})",
                                    "Trung" to "Miền Trung (${UniversityDirectory.centralCount})",
                                    "Bắc" to "Miền Bắc (${UniversityDirectory.northCount})",
                                ).forEach { (value, label) ->
                                    FilterChip(
                                        selected = filter.region == value,
                                        onClick = { viewModel.updateRegion(value) },
                                        label = { Text(label, maxLines = 1) },
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                CompactDropdown(
                                    label = "Loại hình",
                                    selectedLabel = when (filter.uniType) {
                                        "Công lập" -> "Công lập"
                                        "Tư thục" -> "Tư thục"
                                        "Quân đội / Công an" -> "QĐ / CA"
                                        else -> "Tất cả"
                                    },
                                    options = listOf(
                                        "ALL" to "Công & Tư thục",
                                        "Công lập" to "Chỉ Công lập",
                                        "Tư thục" to "Chỉ Tư thục",
                                        "Quân đội / Công an" to "Quân đội / Công an",
                                    ),
                                    onSelect = viewModel::updateUniType,
                                    modifier = Modifier.weight(0.42f),
                                )
                                val selectedUni = UniversityDirectory.findByCode(filter.selectedUniCode)
                                CompactDropdown(
                                    label = "Trường đại học",
                                    selectedLabel = selectedUni?.let { "${it.code} – ${it.name}" } ?: "Tất cả (${unisForRegion.size})",
                                    options = listOf("" to "Tất cả trường (${unisForRegion.size})") +
                                        unisForRegion.map { uni ->
                                            val cnt = savedCountByUni[uni.code] ?: 0
                                            val suffix = if (cnt > 0) " • $cnt ngành" else ""
                                            uni.code to "${uni.name} (${uni.code})$suffix"
                                        },
                                    onSelect = viewModel::updateSelectedUni,
                                    modifier = Modifier.weight(0.58f),
                                )
                            }
                        }

                        // STEP 4: Block A-B-C-D-X-T -> Combination drawer
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            StepHeader(number = "4", title = "Chọn khối → Tổ hợp (A, B, C, D, X, T)")
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                FilterChip(
                                    selected = filter.activeBlock.isEmpty(),
                                    onClick = { viewModel.selectBlock("") },
                                    label = { Text("Tất cả khối") },
                                )
                                ComboDictionary.groups.forEach { grp ->
                                    FilterChip(
                                        selected = filter.activeBlock == grp.code,
                                        onClick = { viewModel.selectBlock(grp.code) },
                                        label = { Text(grp.shortLabel) },
                                    )
                                }
                            }

                            val activeGroup = ComboDictionary.getGroup(filter.activeBlock)
                            AnimatedVisibility(visible = activeGroup != null) {
                                if (activeGroup != null) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            verticalArrangement = Arrangement.spacedBy(6.dp),
                                        ) {
                                            Text(
                                                text = "${activeGroup.title} — chạm để lọc:",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.Bold,
                                            )
                                            FlowRow(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                            ) {
                                                ComboTagButton(
                                                    code = "Tất cả ${activeGroup.code}",
                                                    active = filter.activeCombo.isEmpty(),
                                                    onClick = { viewModel.selectCombo("") },
                                                )
                                                activeGroup.items.forEach { (code, subjects) ->
                                                    ComboTagButton(
                                                        code = code,
                                                        active = filter.activeCombo == code,
                                                        subtitle = subjects,
                                                        onClick = { viewModel.selectCombo(code) },
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            val chosenLabel = when {
                                filter.activeCombo.isNotEmpty() ->
                                    "Đang chọn: ${filter.activeCombo} — ${VietnameseSearch.getSubjectsForCombo(filter.activeCombo)}"
                                filter.activeBlock.isNotEmpty() -> "Đang chọn: Khối ${filter.activeBlock}"
                                else -> "Đang chọn: Tất cả tổ hợp"
                            }
                            Text(
                                text = chosenLabel,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Medium,
                            )
                        }

                        // Action buttons
                        val isAiLoading = uiState.aiLookupState is AiLookupState.Loading
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            MaterialTheme.colorScheme.primary,
                                            MaterialTheme.colorScheme.tertiary,
                                        )
                                    )
                                )
                        ) {
                            Button(
                                onClick = { viewModel.runAiSearch() },
                                enabled = !isAiLoading,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.Transparent,
                                    disabledContainerColor = Color.Transparent,
                                    contentColor = Color.White,
                                    disabledContentColor = Color.White.copy(alpha = 0.85f),
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("ai_search_button"),
                            ) {
                                if (isAiLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp,
                                        color = Color.White,
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("AI đang tra cứu...")
                                } else {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("AI Tra Cứu & Tư Vấn Ngay", fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            OutlinedButton(
                                onClick = viewModel::showLocalFilterResults,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("local_filter_button"),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                            ) {
                                Icon(Icons.Rounded.FilterList, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Lọc kho", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = {
                                    copyToClipboard(context, "Câu lệnh AI", viewModel.buildCurrentPrompt())
                                    viewModel.showBanner("Đã copy câu lệnh AI! Bạn có thể dán vào Gemini hoặc AI khác.")
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("copy_prompt_button"),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                            ) {
                                Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Copy lệnh", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = { viewModel.setPasteSheetVisible(true) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("paste_json_button"),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                            ) {
                                Icon(Icons.Rounded.ContentPaste, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Dán JSON", maxLines = 1)
                            }
                        }
                    }
                }
            }

            if (uiState.bannerMessage != null) {
                item(key = "banner") {
                    StatusBanner(
                        message = uiState.bannerMessage,
                        isError = uiState.bannerIsError,
                        onDismiss = viewModel::dismissBanner,
                    )
                }
            }

            if (uiState.aiLookupState is AiLookupState.Loading) {
                item(key = "ai_loading") {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_loading_card"),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(44.dp),
                                strokeWidth = 4.dp,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = "AI đang tra cứu...",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                            )
                            Text(
                                text = "Đang đối chiếu điểm chuẩn 2024–2026 và tổ hợp phù hợp với mức điểm ${VietnameseSearch.formatScore(filter.targetScore)}/30.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else if (!uiState.hasSearched) {
                item(key = "awaiting_search") {
                    EmptyStatePanel(
                        title = "Sẵn sàng tra cứu",
                        subtitle = "Hãy chọn điểm dự kiến, khối / tổ hợp ở phía trên rồi nhấn \"AI Tra Cứu & Tư Vấn Ngay\" (hoặc \"Lọc kho\") để hiển thị danh sách trường phù hợp.",
                        actionLabel = "AI Tra Cứu & Tư Vấn Ngay",
                        onAction = { viewModel.runAiSearch() },
                    )
                }
            } else {
                item(key = "results_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(
                                text = if (uiState.showingAiResults) "Kết quả AI tra cứu" else "Kho dữ liệu máy",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                            )
                            CompactBadge(
                                text = "${displayedRecords.size}",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.primary,
                                mono = true,
                            )
                        }
                        if (uiState.showingAiResults && displayedRecords.isNotEmpty()) {
                            OutlinedButton(onClick = viewModel::saveAllAiResults) {
                                Icon(Icons.Rounded.BookmarkAdd, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Lưu tất cả")
                            }
                        }
                    }
                }

                if (displayedRecords.isEmpty()) {
                    item(key = "empty") {
                        EmptyStatePanel(
                            title = "Chưa có kết quả khớp bộ lọc",
                            subtitle = "Nhấn \"AI Tra Cứu & Tư Vấn Ngay\" để AI tìm điểm chuẩn 2024–2026 cho ngành hoặc trường này.",
                            actionLabel = "AI Tra Cứu Ngay",
                            onAction = { viewModel.runAiSearch() },
                        )
                    }
                } else {
                    items(
                        items = displayedRecords,
                        key = { "${it.origin}_${it.id}_${it.uniCode}_${it.major}" },
                    ) { record ->
                        AdmissionCard(
                            record = record,
                            userScore = filter.targetScore,
                            isSaved = viewModel.isAlreadySaved(record),
                            onDetailClick = { viewModel.openDetail(record) },
                            onComboClick = viewModel::showComboTooltip,
                            onSaveClick = { viewModel.saveRecord(record) },
                        )
                    }
                }
            }

            item(key = "footer") {
                Text(
                    text = "*Đánh giá rủi ro AI thay thế mang tính tham khảo xu hướng nghề nghiệp. Năm 2025–2026 thi theo GDPT 2018 (4 môn, bổ sung khối X). Luôn đối chiếu đề án tuyển sinh chính thức.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 8.dp),
                )
            }
        }
    }
}

@Composable
private fun StepHeader(number: String, title: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontWeight = FontWeight.Bold,
                ),
                color = MaterialTheme.colorScheme.onPrimary,
            )
        }
        Text(
            text = title.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun LegendDot(label: String, color: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CompactDropdown(
    label: String,
    selectedLabel: String,
    options: List<Pair<String, String>>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = selectedLabel,
            onValueChange = {},
            readOnly = true,
            label = { Text(label, maxLines = 1) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            singleLine = true,
            textStyle = MaterialTheme.typography.bodySmall,
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            options.forEach { (value, text) ->
                DropdownMenuItem(
                    text = { Text(text, style = MaterialTheme.typography.bodySmall) },
                    onClick = {
                        onSelect(value)
                        expanded = false
                    },
                )
            }
        }
    }
}

private fun copyToClipboard(context: Context, label: String, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cm.setPrimaryClip(ClipData.newPlainText(label, text))
}
