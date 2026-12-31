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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppTab
import com.example.ui.HubSection
import com.example.ui.MainViewModel
import com.example.ui.screens.AcademyScreen
import com.example.ui.screens.AiCenterScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.HubScreen
import com.example.ui.screens.StudioScreen
import com.example.ui.theme.IraqiCodeUniverseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: MainViewModel = viewModel()
            val isDark by vm.isDarkTheme.collectAsStateWithLifecycle()

            IraqiCodeUniverseTheme(darkTheme = isDark) {
                IraqiCodeUniverseApp(vm = vm, isDarkTheme = isDark)
            }
        }
    }
}

@Composable
private fun IraqiCodeUniverseApp(
    vm: MainViewModel,
    isDarkTheme: Boolean,
) {
    val currentTab by vm.currentTab.collectAsStateWithLifecycle()
    val selectedCourseId by vm.selectedCourseId.collectAsStateWithLifecycle()
    val selectedTrackId by vm.selectedTrackId.collectAsStateWithLifecycle()
    val studioSubTab by vm.studioSubTab.collectAsStateWithLifecycle()
    val hubSection by vm.hubSection.collectAsStateWithLifecycle()

    val profile by vm.profile.collectAsStateWithLifecycle()
    val progressList by vm.lessonProgress.collectAsStateWithLifecycle()
    val projects by vm.studioProjects.collectAsStateWithLifecycle()
    val activeProjectId by vm.activeProjectId.collectAsStateWithLifecycle()
    val snapshots by vm.activeSnapshots.collectAsStateWithLifecycle()
    val sqlHistory by vm.sqlHistory.collectAsStateWithLifecycle()
    val attempts by vm.challengeAttempts.collectAsStateWithLifecycle()
    val masteredTerms by vm.masteredTerms.collectAsStateWithLifecycle()
    val lastCourseId by vm.lastCourseId.collectAsStateWithLifecycle()
    val codeFontSize by vm.codeFontSize.collectAsStateWithLifecycle()

    val webCode by vm.webCode.collectAsStateWithLifecycle()
    val webRenderVersion by vm.webRenderVersion.collectAsStateWithLifecycle()
    val sqlInput by vm.sqlInput.collectAsStateWithLifecycle()
    val sqlResult by vm.sqlResult.collectAsStateWithLifecycle()
    val sqlSchema by vm.sqlSchema.collectAsStateWithLifecycle()
    val editorCode by vm.editorCode.collectAsStateWithLifecycle()
    val editorLanguage by vm.editorLanguage.collectAsStateWithLifecycle()
    val analysisReport by vm.analysisReport.collectAsStateWithLifecycle()
    val diffLines by vm.diffLines.collectAsStateWithLifecycle()

    val selectedAiModeId by vm.selectedAiModeId.collectAsStateWithLifecycle()
    val aiMessages by vm.aiMessages.collectAsStateWithLifecycle()
    val aiSending by vm.aiSending.collectAsStateWithLifecycle()

    val toastMessage by vm.toastMessage.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(toastMessage) {
        val msg = toastMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            vm.consumeToast()
        }
    }

    // Back press on non-home top-level tabs returns cleanly to Home
    if (currentTab != AppTab.HOME && selectedCourseId == null && selectedTrackId == null &&
        !(currentTab == AppTab.HUB && hubSection != HubSection.MENU)
    ) {
        BackHandler { vm.selectTab(AppTab.HOME) }
    }

    val navIcon: (AppTab, Boolean) -> androidx.compose.ui.graphics.vector.ImageVector = { tab, selected ->
        when (tab) {
            AppTab.HOME -> if (selected) Icons.Rounded.Home else Icons.Outlined.Home
            AppTab.ACADEMY -> if (selected) Icons.Rounded.School else Icons.Outlined.School
            AppTab.STUDIO -> if (selected) Icons.Rounded.Code else Icons.Outlined.Code
            AppTab.AI -> if (selected) Icons.Rounded.AutoAwesome else Icons.Outlined.AutoAwesome
            AppTab.HUB -> if (selected) Icons.Rounded.GridView else Icons.Outlined.GridView
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 840.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
                    ) {
                        AppTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { vm.selectTab(tab) },
                                icon = { Icon(navIcon(tab, selected), contentDescription = tab.label) },
                                label = { Text(tab.label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_${tab.name.lowercase()}"),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                if (useRail) {
                    NavigationRail(modifier = Modifier.fillMaxHeight()) {
                        AppTab.entries.forEach { tab ->
                            val selected = currentTab == tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { vm.selectTab(tab) },
                                icon = { Icon(navIcon(tab, selected), contentDescription = tab.label) },
                                label = { Text(tab.label, maxLines = 1) },
                            )
                        }
                    }
                }
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    Crossfade(targetState = currentTab, label = "tab_crossfade") { tab ->
                        when (tab) {
                            AppTab.HOME -> HomeScreen(
                                profile = profile,
                                progressList = progressList,
                                projectsCount = projects.size,
                                lastCourseId = lastCourseId,
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = vm::toggleDarkTheme,
                                onOpenCourse = vm::openCourse,
                                onOpenTrack = vm::openTrack,
                                onOpenStudio = { vm.openStudio(it) },
                                onOpenHub = vm::openHubSection,
                                onOpenTab = vm::selectTab,
                            )
                            AppTab.ACADEMY -> AcademyScreen(
                                selectedCourseId = selectedCourseId,
                                selectedTrackId = selectedTrackId,
                                progressList = progressList,
                                studentName = profile.displayName,
                                codeFontSize = codeFontSize,
                                onSelectCourse = vm::openCourse,
                                onCloseCourse = vm::closeCourse,
                                onSelectTrack = vm::openTrack,
                                onCloseTrack = vm::closeTrack,
                                onCompleteLesson = vm::markLessonCompleted,
                                onToggleOffline = vm::toggleCourseOfflineDownload,
                                onTryInStudio = { subTab, code, lang -> vm.openStudio(subTab, code, lang) },
                            )
                            AppTab.STUDIO -> StudioScreen(
                                subTab = studioSubTab,
                                codeFontSize = codeFontSize,
                                webCode = webCode,
                                webRenderVersion = webRenderVersion,
                                sqlInput = sqlInput,
                                sqlResult = sqlResult,
                                sqlSchema = sqlSchema,
                                sqlHistory = sqlHistory,
                                projects = projects,
                                activeProjectId = activeProjectId,
                                snapshots = snapshots,
                                editorCode = editorCode,
                                editorLanguage = editorLanguage,
                                analysisReport = analysisReport,
                                diffLines = diffLines,
                                onSubTabChange = vm::setStudioSubTab,
                                onWebCodeChange = vm::updateWebCode,
                                onWebRender = vm::triggerWebRender,
                                onSqlInputChange = vm::updateSqlInput,
                                onRunSql = vm::runSqlQuery,
                                onResetSql = vm::resetSqlSandbox,
                                onEditorCodeChange = vm::updateEditorCode,
                                onEditorLanguageChange = vm::updateEditorLanguage,
                                onAnalyzeCode = vm::runCodeAnalysis,
                                onFormatCode = vm::formatEditorCode,
                                onLoadProject = vm::loadProjectIntoEditor,
                                onSaveNewProject = vm::saveNewProject,
                                onSaveActiveProject = vm::saveActiveProjectChanges,
                                onDeleteProject = vm::deleteProject,
                                onSaveSnapshot = vm::saveSnapshot,
                                onCompareSnapshot = vm::compareWithSnapshot,
                                onClearDiff = vm::clearDiff,
                            )
                            AppTab.AI -> AiCenterScreen(
                                selectedModeId = selectedAiModeId,
                                messages = aiMessages,
                                isSending = aiSending,
                                onSelectMode = vm::selectAiMode,
                                onSendMessage = vm::sendAiMessage,
                                onClearChat = vm::clearCurrentAiChat,
                            )
                            AppTab.HUB -> HubScreen(
                                section = hubSection,
                                profile = profile,
                                progressList = progressList,
                                attempts = attempts,
                                masteredTerms = masteredTerms,
                                isDarkTheme = isDarkTheme,
                                codeFontSize = codeFontSize,
                                onSelectSection = vm::openHubSection,
                                onSubmitChallenge = vm::submitChallenge,
                                onSaveBlueprint = vm::saveBlueprintAsProject,
                                onToggleMasteredTerm = vm::toggleMasteredTerm,
                                onToggleTheme = vm::toggleDarkTheme,
                                onFontSizeChange = vm::setCodeFontSize,
                                onUpdateName = vm::updateProfileName,
                                onResetProgress = vm::resetAllLocalProgress,
                            )
                        }
                    }
                }
            }
        }
    }
}
