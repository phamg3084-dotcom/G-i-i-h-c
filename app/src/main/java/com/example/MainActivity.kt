package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.AppTab
import com.example.firebase.configureAppCheck
import com.example.ui.components.AdmissionDetailSheet
import com.example.ui.components.ComboTooltipDialog
import com.example.ui.components.PasteJsonDialog
import com.example.ui.screens.AiSearchScreen
import com.example.ui.screens.BlocksScreen
import com.example.ui.screens.MajorsScreen
import com.example.ui.screens.SavedDbScreen
import com.example.ui.screens.UniversitiesScreen
import com.example.ui.theme.TraCuuDaiHocTheme
import com.example.ui.viewmodel.AdmissionViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent BEFORE Compose UI or ViewModels
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            TraCuuDaiHocTheme {
                TraCuuDaiHocApp()
            }
        }
    }
}

@Composable
private fun TraCuuDaiHocApp(
    viewModel: AdmissionViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val savedDb by viewModel.savedDb.collectAsStateWithLifecycle()
    val displayedRecords by viewModel.displayedRecords.collectAsStateWithLifecycle()

    // Return to primary tab on system back press from secondary tabs
    BackHandler(enabled = uiState.currentTab != AppTab.AI_SEARCH) {
        viewModel.selectTab(AppTab.AI_SEARCH)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (!useRail) {
                    NavigationBar {
                        AppTab.entries.forEach { tab ->
                            val selected = uiState.currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.label,
                                    )
                                },
                                label = {
                                    Text(
                                        text = shortTabLabel(tab),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                },
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail {
                        AppTab.entries.forEach { tab ->
                            val selected = uiState.currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(tab) },
                                icon = {
                                    Icon(
                                        imageVector = tabIcon(tab, selected),
                                        contentDescription = tab.label,
                                    )
                                },
                                label = { Text(shortTabLabel(tab), maxLines = 1) },
                            )
                        }
                    }
                }
                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    Crossfade(
                        targetState = uiState.currentTab,
                        label = "tab_crossfade",
                    ) { tab ->
                        when (tab) {
                            AppTab.AI_SEARCH -> AiSearchScreen(uiState, savedDb, displayedRecords, viewModel)
                            AppTab.MAJORS -> MajorsScreen(uiState, savedDb, viewModel)
                            AppTab.UNIVERSITIES -> UniversitiesScreen(uiState, savedDb, viewModel)
                            AppTab.SAVED -> SavedDbScreen(uiState, savedDb, viewModel)
                            AppTab.BLOCKS -> BlocksScreen(viewModel)
                        }
                    }
                }
            }
        }
    }

    // Modal sheets & dialogs
    val detail = uiState.detailRecord
    if (detail != null) {
        AdmissionDetailSheet(
            record = detail,
            userScore = uiState.filter.targetScore,
            isSaved = viewModel.isAlreadySaved(detail),
            onSave = {
                viewModel.saveRecord(detail)
                viewModel.closeDetail()
            },
            onDismiss = viewModel::closeDetail,
        )
    }

    val comboCode = uiState.comboTooltipCode
    if (comboCode != null) {
        ComboTooltipDialog(
            comboCode = comboCode,
            onDismiss = viewModel::dismissComboTooltip,
        )
    }

    if (uiState.showPasteSheet) {
        PasteJsonDialog(
            onParse = viewModel::parseAndShowPastedJson,
            onDismiss = { viewModel.setPasteSheetVisible(false) },
        )
    }
}

private fun shortTabLabel(tab: AppTab): String = when (tab) {
    AppTab.AI_SEARCH -> "AI"
    AppTab.MAJORS -> "Ngành"
    AppTab.UNIVERSITIES -> "226 ĐH"
    AppTab.SAVED -> "Đã lưu"
    AppTab.BLOCKS -> "Tổ hợp"
}

private fun tabIcon(tab: AppTab, selected: Boolean) = when (tab) {
    AppTab.AI_SEARCH -> if (selected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
    AppTab.MAJORS -> if (selected) Icons.Rounded.MenuBook else Icons.Outlined.MenuBook
    AppTab.UNIVERSITIES -> if (selected) Icons.Rounded.School else Icons.Outlined.School
    AppTab.SAVED -> if (selected) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder
    AppTab.BLOCKS -> if (selected) Icons.Rounded.Category else Icons.Outlined.Category
}
