package com.example.ui.screens

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.AdmissionRecord
import com.example.ui.components.AiRiskPill
import com.example.ui.components.CompactBadge
import com.example.ui.components.EmptyStatePanel
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.viewmodel.AdmissionViewModel
import com.example.ui.viewmodel.MainUiState
import com.example.util.VietnameseSearch

@Composable
fun SavedDbScreen(
    uiState: MainUiState,
    savedDb: List<AdmissionRecord>,
    viewModel: AdmissionViewModel,
) {
    val context = LocalContext.current
    val filteredRows = remember(savedDb, uiState.savedSearchQuery) {
        savedDb.filter { VietnameseSearch.matchesAdmission(it, uiState.savedSearchQuery) }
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Kho dữ liệu đã lưu",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        CompactBadge(
                            text = "${savedDb.size} dòng",
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.primary,
                            mono = true,
                        )
                    }
                    OutlinedTextField(
                        value = uiState.savedSearchQuery,
                        onValueChange = viewModel::updateSavedSearchQuery,
                        placeholder = { Text("Tìm trường, ngành, tổ hợp...") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        trailingIcon = {
                            if (uiState.savedSearchQuery.isNotEmpty()) {
                                IconButton(onClick = { viewModel.updateSavedSearchQuery("") }) {
                                    Icon(Icons.Rounded.Clear, contentDescription = "Xóa tìm kiếm")
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("saved_db_search"),
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        OutlinedButton(
                            onClick = { shareText(context, "kho_dai_hoc.csv", viewModel.buildExportCsv(), "text/csv") },
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Xuất CSV", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = { shareText(context, "kho_dai_hoc.json", viewModel.buildExportJson(), "application/json") },
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        ) {
                            Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Xuất JSON", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = viewModel::requestResetDb,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 10.dp),
                        ) {
                            Icon(Icons.Rounded.RestartAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Khôi phục", maxLines = 1)
                        }
                    }
                }
            }

            if (filteredRows.isEmpty()) {
                item(key = "empty") {
                    EmptyStatePanel(
                        title = "Không có dữ liệu phù hợp",
                        subtitle = "Thử đổi từ khóa tìm kiếm hoặc khôi phục bộ dữ liệu gốc.",
                    )
                }
            } else {
                items(filteredRows, key = { it.id }) { row ->
                    Card(
                        onClick = { viewModel.openDetail(row) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(start = 14.dp, end = 6.dp, top = 12.dp, bottom = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${row.uniName} (${row.uniCode}) • ${row.region}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Text(
                                        text = row.major,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                                IconButton(onClick = { viewModel.confirmDeleteRecord(row) }) {
                                    Icon(
                                        Icons.Rounded.DeleteOutline,
                                        contentDescription = "Xóa dòng dữ liệu",
                                        tint = MaterialTheme.colorScheme.error,
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(end = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "24: ${VietnameseSearch.formatScore(row.score2024)}  •  25: ${VietnameseSearch.formatScore(row.score2025)}  •  26: ${VietnameseSearch.formatScore(row.score2026)}",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                AiRiskPill(row.aiRisk)
                            }
                            Text(
                                text = "Việc làm: ${row.employment} • Học phí: ${row.tuition}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(end = 8.dp),
                            )
                        }
                    }
                }
            }
        }
    }

    if (uiState.recordPendingDelete != null) {
        val target = uiState.recordPendingDelete
        AlertDialog(
            onDismissRequest = viewModel::dismissDeleteRecord,
            title = { Text("Xóa dòng dữ liệu?") },
            text = { Text("Bạn có chắc muốn xóa \"${target.major}\" của ${target.uniName} khỏi kho máy?") },
            confirmButton = {
                TextButton(
                    onClick = viewModel::executeDeleteRecord,
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                ) {
                    Text("Xóa")
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissDeleteRecord) { Text("Hủy") }
            },
        )
    }

    if (uiState.showResetConfirm) {
        AlertDialog(
            onDismissRequest = viewModel::dismissResetDb,
            title = { Text("Khôi phục dữ liệu gốc?") },
            text = { Text("Toàn bộ kho máy sẽ quay về bộ dữ liệu kiểm chứng ban đầu.") },
            confirmButton = {
                TextButton(
                    onClick = viewModel::executeResetDb,
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                ) {
                    Text("Khôi phục")
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::dismissResetDb) { Text("Hủy") }
            },
        )
    }
}

private fun shareText(context: Context, title: String, content: String, mimeType: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, title)
        putExtra(Intent.EXTRA_TEXT, content)
    }
    val chooser = Intent.createChooser(sendIntent, "Chia sẻ $title ($mimeType)")
    context.startActivity(chooser)
}
