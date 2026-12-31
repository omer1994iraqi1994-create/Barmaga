package com.example.ui.screens

import android.annotation.SuppressLint
import android.webkit.ConsoleMessage
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.data.db.ProjectSnapshotEntity
import com.example.data.db.SqlHistoryEntity
import com.example.data.db.StudioProjectEntity
import com.example.data.repository.CodeAnalysisReport
import com.example.data.repository.DiffLine
import com.example.data.repository.DiffType
import com.example.data.repository.SqlExecutionResult
import com.example.data.repository.SqlTableSchema
import com.example.ui.StudioSubTab
import com.example.ui.components.StatusBadge
import com.example.ui.theme.BabylonGold
import com.example.ui.theme.CodeBg
import com.example.ui.theme.CodePlain
import com.example.ui.theme.CodeTextStyle
import com.example.ui.theme.EmeraldVerified

@Composable
fun StudioScreen(
    subTab: StudioSubTab,
    codeFontSize: Int,
    webCode: String,
    webRenderVersion: Int,
    sqlInput: String,
    sqlResult: SqlExecutionResult?,
    sqlSchema: List<SqlTableSchema>,
    sqlHistory: List<SqlHistoryEntity>,
    projects: List<StudioProjectEntity>,
    activeProjectId: Long?,
    snapshots: List<ProjectSnapshotEntity>,
    editorCode: String,
    editorLanguage: String,
    analysisReport: CodeAnalysisReport?,
    diffLines: List<DiffLine>,
    onSubTabChange: (StudioSubTab) -> Unit,
    onWebCodeChange: (String) -> Unit,
    onWebRender: () -> Unit,
    onSqlInputChange: (String) -> Unit,
    onRunSql: (String) -> Unit,
    onResetSql: () -> Unit,
    onEditorCodeChange: (String) -> Unit,
    onEditorLanguageChange: (String) -> Unit,
    onAnalyzeCode: () -> Unit,
    onFormatCode: () -> Unit,
    onLoadProject: (StudioProjectEntity) -> Unit,
    onSaveNewProject: (String, String, String, String, String) -> Unit,
    onSaveActiveProject: () -> Unit,
    onDeleteProject: (Long) -> Unit,
    onSaveSnapshot: (String) -> Unit,
    onCompareSnapshot: (ProjectSnapshotEntity) -> Unit,
    onClearDiff: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text("استوديو التطوير الاحترافي", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
                Text("بيئة تطوير ومختبرات تنفيذ حقيقية داخل هاتفك", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            StatusBadge("محلي آمن", EmeraldVerified)
        }

        SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
            StudioSubTab.entries.forEachIndexed { idx, tab ->
                SegmentedButton(
                    selected = subTab == tab,
                    onClick = { onSubTabChange(tab) },
                    shape = SegmentedButtonDefaults.itemShape(idx, StudioSubTab.entries.size),
                    modifier = Modifier.testTag("studio_tab_${tab.name.lowercase()}"),
                ) {
                    Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
        }

        when (subTab) {
            StudioSubTab.WEB -> WebLiveLab(
                webCode = webCode,
                renderVersion = webRenderVersion,
                codeFontSize = codeFontSize,
                onCodeChange = onWebCodeChange,
                onRender = onWebRender,
            )
            StudioSubTab.SQL -> SqliteCommandLab(
                sqlInput = sqlInput,
                result = sqlResult,
                schema = sqlSchema,
                history = sqlHistory,
                codeFontSize = codeFontSize,
                onSqlChange = onSqlInputChange,
                onRun = onRunSql,
                onReset = onResetSql,
            )
            StudioSubTab.EDITOR -> CodeEditorLab(
                projects = projects,
                activeProjectId = activeProjectId,
                snapshots = snapshots,
                editorCode = editorCode,
                editorLanguage = editorLanguage,
                codeFontSize = codeFontSize,
                report = analysisReport,
                diffLines = diffLines,
                onCodeChange = onEditorCodeChange,
                onLanguageChange = onEditorLanguageChange,
                onAnalyze = onAnalyzeCode,
                onFormat = onFormatCode,
                onLoadProject = onLoadProject,
                onSaveNew = onSaveNewProject,
                onSaveActive = onSaveActiveProject,
                onDeleteProject = onDeleteProject,
                onSaveSnapshot = onSaveSnapshot,
                onCompareSnapshot = onCompareSnapshot,
                onClearDiff = onClearDiff,
            )
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun WebLiveLab(
    webCode: String,
    renderVersion: Int,
    codeFontSize: Int,
    onCodeChange: (String) -> Unit,
    onRender: () -> Unit,
) {
    val consoleLogs = remember { mutableStateListOf<String>() }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                StatusBadge("تنفيذ HTML/CSS/JS حقيقي داخل WebView معزول", BabylonGold)
                Button(
                    onClick = {
                        consoleLogs.clear()
                        onRender()
                    },
                    modifier = Modifier.testTag("web_run_button"),
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("تشغيل المعاينة")
                }
            }
        }

        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f), RoundedCornerShape(18.dp)),
                shape = RoundedCornerShape(18.dp),
                color = Color(0xFF070B14),
            ) {
                AndroidView(
                    factory = { ctx ->
                        WebView(ctx).apply {
                            settings.javaScriptEnabled = true
                            settings.allowFileAccess = false
                            settings.allowContentAccess = false
                            settings.cacheMode = WebSettings.LOAD_NO_CACHE
                            settings.domStorageEnabled = false
                            webChromeClient = object : WebChromeClient() {
                                override fun onConsoleMessage(msg: ConsoleMessage): Boolean {
                                    consoleLogs.add("[${msg.messageLevel()}] ${msg.message()}")
                                    return true
                                }
                            }
                            tag = 0
                        }
                    },
                    update = { webView ->
                        if (webView.tag != renderVersion) {
                            webView.tag = renderVersion
                            webView.loadDataWithBaseURL(
                                null,
                                webCode,
                                "text/html",
                                "UTF-8",
                                null,
                            )
                        }
                    },
                    modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(18.dp)),
                )
            }
        }

        if (consoleLogs.isNotEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = CodeBg,
                ) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Console Output", style = CodeTextStyle.copy(fontSize = 11.sp, fontWeight = FontWeight.Bold), color = BabylonGold)
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            consoleLogs.takeLast(6).forEach { line ->
                                Text(line, style = CodeTextStyle.copy(fontSize = 12.sp), color = EmeraldVerified)
                            }
                        }
                    }
                }
            }
        }

        item {
            Text("كود الصفحة (HTML / CSS / JS)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
            Spacer(Modifier.height(6.dp))
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                OutlinedTextField(
                    value = webCode,
                    onValueChange = onCodeChange,
                    textStyle = CodeTextStyle.copy(fontSize = codeFontSize.sp, color = MaterialTheme.colorScheme.onSurface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .testTag("web_code_input"),
                    shape = RoundedCornerShape(14.dp),
                )
            }
        }
    }
}

@Composable
private fun SqliteCommandLab(
    sqlInput: String,
    result: SqlExecutionResult?,
    schema: List<SqlTableSchema>,
    history: List<SqlHistoryEntity>,
    codeFontSize: Int,
    onSqlChange: (String) -> Unit,
    onRun: (String) -> Unit,
    onReset: () -> Unit,
) {
    val quickQueries = listOf(
        "كل الطلاب" to "SELECT * FROM students ORDER BY xp DESC;",
        "JOIN الدورات" to "SELECT s.full_name, c.title, e.progress_pct FROM enrollments e JOIN students s ON s.id=e.student_id JOIN courses c ON c.id=e.course_id ORDER BY e.progress_pct DESC;",
        "إحصاء المدن" to "SELECT city, COUNT(*) AS count, AVG(xp) AS avg_xp FROM students GROUP BY city;",
        "المشاريع" to "SELECT title, tech_stack, stars FROM projects ORDER BY stars DESC;",
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                StatusBadge("محرك SQLite حقيقي معزول", Color(0xFF22D3EE))
                OutlinedButton(onClick = onReset, modifier = Modifier.testTag("sql_reset_button")) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("إعادة ضبط")
                }
            }
        }

        // Schema explorer
        if (schema.isNotEmpty()) {
            item {
                Text("جداول القاعدة التجريبية", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(schema, key = { it.tableName }) { tbl ->
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSqlChange("SELECT * FROM ${tbl.tableName} LIMIT 25;") },
                            color = MaterialTheme.colorScheme.surfaceContainer,
                        ) {
                            Column(
                                modifier = Modifier
                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(14.dp))
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Rounded.Storage, contentDescription = null, tint = Color(0xFF22D3EE), modifier = Modifier.size(14.dp))
                                    Text("${tbl.tableName} (${tbl.rowCount})", style = CodeTextStyle.copy(fontSize = 12.sp, fontWeight = FontWeight.Bold))
                                }
                                Text(
                                    tbl.columns.take(3).joinToString(" · "),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Quick sample queries
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(quickQueries) { (label, query) ->
                    FilterChip(
                        selected = false,
                        onClick = {
                            onSqlChange(query)
                            onRun(query)
                        },
                        label = { Text(label) },
                    )
                }
            }
        }

        item {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                OutlinedTextField(
                    value = sqlInput,
                    onValueChange = onSqlChange,
                    textStyle = CodeTextStyle.copy(fontSize = codeFontSize.sp),
                    label = { Text("استعلام SQL") },
                    modifier = Modifier.fillMaxWidth().height(130.dp).testTag("sql_query_input"),
                    shape = RoundedCornerShape(14.dp),
                )
            }
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = { onRun(sqlInput) },
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("sql_execute_button"),
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("تنفيذ الاستعلام فعلياً", fontWeight = FontWeight.Bold)
            }
        }

        if (result != null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = if (result.success) EmeraldVerified.copy(alpha = 0.12f) else MaterialTheme.colorScheme.errorContainer,
                ) {
                    Text(
                        text = result.message,
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                        color = if (result.success) EmeraldVerified else MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            }
            if (result.columns.isNotEmpty()) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp)),
                        shape = RoundedCornerShape(14.dp),
                        color = CodeBg,
                    ) {
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Column(
                                modifier = Modifier
                                    .horizontalScroll(rememberScrollState())
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                                    result.columns.forEach { col ->
                                        Text(
                                            col,
                                            style = CodeTextStyle.copy(fontWeight = FontWeight.Bold, fontSize = 12.sp),
                                            color = Color(0xFF38BDF8),
                                            modifier = Modifier.width(120.dp),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                }
                                Box(Modifier.height(1.dp).fillMaxWidth().background(Color(0xFF334155)))
                                result.rows.forEach { row ->
                                    Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                                        row.forEach { cell ->
                                            Text(
                                                cell,
                                                style = CodeTextStyle.copy(fontSize = 12.sp),
                                                color = CodePlain,
                                                modifier = Modifier.width(120.dp),
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis,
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

        if (history.isNotEmpty()) {
            item {
                Text("آخر الاستعلامات المنفذة", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
            }
            items(history.take(6), key = { it.id }) { item ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSqlChange(item.queryText) },
                    color = MaterialTheme.colorScheme.surfaceContainer,
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Text(
                                item.queryText,
                                style = CodeTextStyle.copy(fontSize = 12.sp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = if (item.succeeded) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.error,
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CodeEditorLab(
    projects: List<StudioProjectEntity>,
    activeProjectId: Long?,
    snapshots: List<ProjectSnapshotEntity>,
    editorCode: String,
    editorLanguage: String,
    codeFontSize: Int,
    report: CodeAnalysisReport?,
    diffLines: List<DiffLine>,
    onCodeChange: (String) -> Unit,
    onLanguageChange: (String) -> Unit,
    onAnalyze: () -> Unit,
    onFormat: () -> Unit,
    onLoadProject: (StudioProjectEntity) -> Unit,
    onSaveNew: (String, String, String, String, String) -> Unit,
    onSaveActive: () -> Unit,
    onDeleteProject: (Long) -> Unit,
    onSaveSnapshot: (String) -> Unit,
    onCompareSnapshot: (ProjectSnapshotEntity) -> Unit,
    onClearDiff: () -> Unit,
) {
    var showNewDialog by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var showSnapshotDialog by remember { mutableStateOf(false) }
    var snapLabel by remember { mutableStateOf("") }

    val supportedLangs = listOf("Kotlin", "Python", "JavaScript", "TypeScript", "SQL", "HTML", "C++", "Java", "Bash")

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp),
    ) {
        // Honest Execution Note
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(Icons.Rounded.Info, contentDescription = null, tint = BabylonGold, modifier = Modifier.size(18.dp))
                    Text(
                        "هذا المحرر يوفّر فحص بنية وأمان حقيقي وتنسيق ومقارنة نسخ (Diff). التنفيذ الفعلي متوفر مباشرةً بمختبر الويب و SQLite، أما اللغات المترجمة فتحتاج بيئة تشغيل خارجية.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        // Projects bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("مشاريعك المحفوظة (${projects.size})", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                TextButton(onClick = { showNewDialog = true }, modifier = Modifier.testTag("studio_new_project_button")) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text("مشروع جديد")
                }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(projects, key = { it.id }) { proj ->
                    val active = proj.id == activeProjectId
                    FilterChip(
                        selected = active,
                        onClick = { onLoadProject(proj) },
                        label = { Text("${proj.name} (${proj.language})", maxLines = 1) },
                    )
                }
            }
        }

        // Language chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(supportedLangs) { lang ->
                    FilterChip(
                        selected = editorLanguage.equals(lang, true),
                        onClick = { onLanguageChange(lang) },
                        label = { Text(lang) },
                    )
                }
            }
        }

        // Editor text field
        item {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                OutlinedTextField(
                    value = editorCode,
                    onValueChange = onCodeChange,
                    textStyle = CodeTextStyle.copy(fontSize = codeFontSize.sp),
                    modifier = Modifier.fillMaxWidth().height(230.dp).testTag("studio_code_editor"),
                    shape = RoundedCornerShape(14.dp),
                )
            }
        }

        // Action toolbar
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onAnalyze, modifier = Modifier.weight(1f).testTag("studio_analyze_button")) {
                    Icon(Icons.Rounded.BugReport, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("فحص الكود", maxLines = 1)
                }
                OutlinedButton(onClick = onFormat, modifier = Modifier.weight(1f).testTag("studio_format_button")) {
                    Icon(Icons.Rounded.AutoFixHigh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("تنسيق", maxLines = 1)
                }
            }
            Spacer(Modifier.height(6.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = { if (activeProjectId != null) onSaveActive() else showNewDialog = true },
                    modifier = Modifier.weight(1f),
                ) {
                    Icon(Icons.Rounded.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("حفظ")
                }
                OutlinedButton(onClick = { showSnapshotDialog = true }, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("نسخة Diff")
                }
                if (activeProjectId != null) {
                    IconButton(onClick = { onDeleteProject(activeProjectId) }) {
                        Icon(Icons.Rounded.Delete, contentDescription = "حذف المشروع", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }

        // Analysis Report
        if (report != null) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("تقرير تحليل الكود الحقيقي", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                            StatusBadge("${report.qualityScore}/100", if (report.qualityScore >= 80) EmeraldVerified else BabylonGold)
                        }
                        Text(
                            "الأسطر: ${report.totalLines} • الدوال: ${report.functionCount} • الأصناف: ${report.classCount} • التعليقات: ${report.commentLines} • الأقواس: ${if (report.bracketsBalanced) "متطابقة ✓" else "بيها خطأ ✗"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        if (report.issues.isEmpty()) {
                            Text("ممتاز! ما لقينا أخطاء أقواس أو تحذيرات أمنية بسيطة.", style = MaterialTheme.typography.bodySmall, color = EmeraldVerified)
                        } else {
                            report.issues.forEach { issue ->
                                Text(
                                    "[${issue.severity}] سطر ${issue.line}: ${issue.message}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (issue.severity == "خطأ") MaterialTheme.colorScheme.error else BabylonGold,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Snapshots for Diff
        if (snapshots.isNotEmpty()) {
            item {
                Text("النسخ المحفوظة للمقارنة (Snapshots)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(snapshots, key = { it.id }) { snap ->
                        OutlinedButton(onClick = { onCompareSnapshot(snap) }) {
                            Icon(Icons.Rounded.CompareArrows, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(snap.label)
                        }
                    }
                }
            }
        }

        if (diffLines.isNotEmpty()) {
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("مقارنة التعديلات (Diff)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                    TextButton(onClick = onClearDiff) { Text("إغلاق") }
                }
                Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), color = CodeBg) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Column(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(10.dp)) {
                            diffLines.filter { it.type != DiffType.SAME }.ifEmpty { diffLines.take(10) }.forEach { line ->
                                val bg = when (line.type) {
                                    DiffType.ADDED -> Color(0x3310B981)
                                    DiffType.REMOVED -> Color(0x33F43F5E)
                                    DiffType.SAME -> Color.Transparent
                                }
                                val prefix = when (line.type) {
                                    DiffType.ADDED -> "+ "
                                    DiffType.REMOVED -> "- "
                                    DiffType.SAME -> "  "
                                }
                                Text(
                                    "$prefix${line.lineNumber}: ${line.text}",
                                    style = CodeTextStyle.copy(fontSize = 12.sp),
                                    color = CodePlain,
                                    modifier = Modifier.background(bg).padding(horizontal = 6.dp, vertical = 2.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showNewDialog) {
        AlertDialog(
            onDismissRequest = { showNewDialog = false },
            title = { Text("حفظ مشروع جديد بالاستوديو") },
            text = {
                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    label = { Text("اسم المشروع") },
                    singleLine = true,
                )
            },
            confirmButton = {
                Button(onClick = {
                    onSaveNew(newName, editorLanguage, "مشروع شخصي", "محفوظ داخل الاستوديو المحلي", editorCode)
                    newName = ""
                    showNewDialog = false
                }) { Text("حفظ") }
            },
            dismissButton = { TextButton(onClick = { showNewDialog = false }) { Text("إلغاء") } },
        )
    }

    if (showSnapshotDialog) {
        AlertDialog(
            onDismissRequest = { showSnapshotDialog = false },
            title = { Text("حفظ نسخة احتياطية (Snapshot)") },
            text = {
                OutlinedTextField(
                    value = snapLabel,
                    onValueChange = { snapLabel = it },
                    label = { Text("اسم النسخة مثلاً v1.1") },
                    singleLine = true,
                )
            },
            confirmButton = {
                Button(onClick = {
                    onSaveSnapshot(snapLabel)
                    snapLabel = ""
                    showSnapshotDialog = false
                }) { Text("حفظ النسخة") }
            },
            dismissButton = { TextButton(onClick = { showSnapshotDialog = false }) { Text("إلغاء") } },
        )
    }
}
