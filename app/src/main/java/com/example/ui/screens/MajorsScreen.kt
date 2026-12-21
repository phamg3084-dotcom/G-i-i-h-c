package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.catalog.MajorCatalog
import com.example.data.model.AdmissionRecord
import com.example.ui.components.CompactBadge
import com.example.ui.components.EmptyStatePanel
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalSemanticColors
import com.example.ui.viewmodel.AdmissionViewModel
import com.example.ui.viewmodel.MainUiState
import com.example.util.VietnameseSearch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MajorsScreen(
    uiState: MainUiState,
    savedDb: List<AdmissionRecord>,
    viewModel: AdmissionViewModel,
) {
    val sem = LocalSemanticColors.current
    val normalizedQuery = remember(uiState.majorCatalogQuery) {
        VietnameseSearch.normalize(uiState.majorCatalogQuery)
    }

    val filteredCategories = remember(normalizedQuery) {
        MajorCatalog.categories.mapNotNull { cat ->
            val list = if (normalizedQuery.isEmpty()) cat.majors
            else cat.majors.filter { VietnameseSearch.normalize(it).contains(normalizedQuery) }
            if (list.isEmpty()) null else cat.copy(majors = list)
        }
    }

    val normalizedSavedMajors = remember(savedDb) {
        savedDb.map { VietnameseSearch.normalize(it.major) }
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Danh mục đầy đủ ngành Đại học",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "${MajorCatalog.allMajorNames.size} ngành chuẩn Việt Nam. Chạm vào ngành bất kỳ để lọc điểm chuẩn thật hoặc nhờ AI tra cứu.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    OutlinedTextField(
                        value = uiState.majorCatalogQuery,
                        onValueChange = viewModel::updateMajorCatalogQuery,
                        placeholder = { Text("Tìm nhanh tên ngành...") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        trailingIcon = {
                            if (uiState.majorCatalogQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateMajorCatalogQuery("") }) {
                                    Icon(Icons.Rounded.Clear, contentDescription = "Xóa tìm kiếm")
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("major_catalog_search"),
                    )
                }
            }

            if (filteredCategories.isEmpty()) {
                item(key = "empty") {
                    EmptyStatePanel(
                        title = "Không tìm thấy ngành phù hợp",
                        subtitle = "Thử từ khóa ngắn hơn hoặc tìm không dấu (VD: su pham, y khoa, o to).",
                    )
                }
            } else {
                items(filteredCategories, key = { it.name }) { category ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = category.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f),
                                )
                                CompactBadge(
                                    text = "${category.majors.size}",
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    mono = true,
                                )
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                category.majors.forEach { major ->
                                    val mNorm = VietnameseSearch.normalize(major)
                                    val count = normalizedSavedMajors.count { it == mNorm || it.contains(mNorm) }
                                    Surface(
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(999.dp))
                                            .clickable { viewModel.pickMajorFromCatalog(major) },
                                        shape = RoundedCornerShape(999.dp),
                                        color = if (count > 0) sem.safeBg else MaterialTheme.colorScheme.background,
                                        border = BorderStroke(
                                            1.dp,
                                            if (count > 0) sem.safeFg.copy(alpha = 0.35f)
                                            else MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
                                        ),
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Text(
                                                text = major,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                            )
                                            Text(
                                                text = if (count > 0) "($count)" else "• AI",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontFamily = JetBrainsMonoFamily,
                                                    fontWeight = FontWeight.Bold,
                                                ),
                                                color = if (count > 0) sem.safeFg else MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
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
}
