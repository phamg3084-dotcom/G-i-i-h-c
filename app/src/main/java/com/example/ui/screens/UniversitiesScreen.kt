package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.catalog.UniversityDirectory
import com.example.data.model.AdmissionRecord
import com.example.ui.components.CompactBadge
import com.example.ui.components.EmptyStatePanel
import com.example.ui.theme.LocalSemanticColors
import com.example.ui.viewmodel.AdmissionViewModel
import com.example.ui.viewmodel.MainUiState
import com.example.util.VietnameseSearch

@Composable
fun UniversitiesScreen(
    uiState: MainUiState,
    savedDb: List<AdmissionRecord>,
    viewModel: AdmissionViewModel,
) {
    val sem = LocalSemanticColors.current
    val dir = uiState.directory
    val countsByCode = remember(savedDb) { savedDb.groupingBy { it.uniCode }.eachCount() }

    val filteredUnis = remember(dir) {
        UniversityDirectory.all.filter { u ->
            if (dir.region != "ALL" && u.region != dir.region) return@filter false
            if (dir.type.isNotEmpty() && u.type != dir.type) return@filter false
            VietnameseSearch.matchesUniversity(u.name, u.code, u.province, dir.query)
        }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item(key = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Danh bạ ${UniversityDirectory.totalCount} trường Đại học",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "Đầy đủ ${UniversityDirectory.southCount} trường Miền Nam (không gồm Cao đẳng), ${UniversityDirectory.centralCount} Miền Trung và ${UniversityDirectory.northCount} Miền Bắc.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        listOf(
                            "Nam" to "Miền Nam (${UniversityDirectory.southCount})",
                            "ALL" to "Tất cả (${UniversityDirectory.totalCount})",
                            "Trung" to "Miền Trung (${UniversityDirectory.centralCount})",
                            "Bắc" to "Miền Bắc (${UniversityDirectory.northCount})",
                        ).forEach { (value, label) ->
                            FilterChip(
                                selected = dir.region == value,
                                onClick = { viewModel.updateDirectoryRegion(value) },
                                label = { Text(label) },
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        listOf(
                            "" to "Mọi loại hình",
                            "Công lập" to "Công lập",
                            "Tư thục" to "Tư thục",
                            "Quân đội / Công an" to "Quân đội / Công an",
                        ).forEach { (value, label) ->
                            FilterChip(
                                selected = dir.type == value,
                                onClick = { viewModel.updateDirectoryType(value) },
                                label = { Text(label) },
                            )
                        }
                    }
                    OutlinedTextField(
                        value = dir.query,
                        onValueChange = viewModel::updateDirectoryQuery,
                        placeholder = { Text("Tìm tên trường, mã trường, tỉnh (VD: Trà Vinh, DThu...)") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        trailingIcon = {
                            if (dir.query.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateDirectoryQuery("") }) {
                                    Icon(Icons.Rounded.Clear, contentDescription = "Xóa tìm kiếm")
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("university_directory_search"),
                    )
                    Text(
                        text = "Đang hiển thị ${filteredUnis.size} trường đại học (không gồm Cao đẳng).",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            if (filteredUnis.isEmpty()) {
                item(key = "empty") {
                    EmptyStatePanel(
                        title = "Không tìm thấy trường phù hợp",
                        subtitle = "Hãy thử chuyển miền sang \"Tất cả\" hoặc xóa bộ lọc loại hình.",
                    )
                }
            } else {
                items(filteredUnis, key = { it.code }) { uni ->
                    val count = countsByCode[uni.code] ?: 0
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = uni.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                CompactBadge(
                                    text = uni.code,
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.primary,
                                    mono = true,
                                )
                                CompactBadge(
                                    text = "${uni.region} • ${uni.province}",
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                CompactBadge(
                                    text = uni.type,
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = if (count > 0) "Sẵn $count ngành đã lưu" else "Chưa nạp điểm",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (count > 0) sem.safeFg else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold,
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    if (count > 0) {
                                        OutlinedButton(
                                            onClick = { viewModel.viewUniversityInSearch(uni.code) },
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                        ) {
                                            Text("Xem")
                                        }
                                    }
                                    Button(
                                        onClick = { viewModel.aiLookupUniversity(uni.code) },
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                    ) {
                                        Icon(
                                            Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp),
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("AI tìm điểm")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
