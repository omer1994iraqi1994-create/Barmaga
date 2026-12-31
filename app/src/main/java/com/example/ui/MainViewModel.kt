package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.catalog.aiAssistantModes
import com.example.data.catalog.allLanguageCourses
import com.example.data.catalog.studioStarterTemplates
import com.example.data.db.AiChatMessageEntity
import com.example.data.db.AppDatabase
import com.example.data.db.ChallengeAttemptEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.MasteredTermEntity
import com.example.data.db.ProjectSnapshotEntity
import com.example.data.db.SqlHistoryEntity
import com.example.data.db.StudioProjectEntity
import com.example.data.db.UserProfileEntity
import com.example.data.model.ChallengeItem
import com.example.data.model.ProjectBlueprint
import com.example.data.repository.AiRepository
import com.example.data.repository.CodeAnalysisReport
import com.example.data.repository.CodeAnalyzer
import com.example.data.repository.DiffLine
import com.example.data.repository.PlaceholderAiRepository
import com.example.data.repository.PreferencesRepository
import com.example.data.repository.SqlExecutionResult
import com.example.data.repository.SqlSandboxEngine
import com.example.data.repository.SqlTableSchema
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch

enum class AppTab(val label: String) {
    HOME("الرئيسية"),
    ACADEMY("الأكاديمية"),
    STUDIO("الاستوديو"),
    AI("الذكاء"),
    HUB("أكثر"),
}

enum class StudioSubTab(val label: String) {
    WEB("مختبر الويب"),
    SQL("مختبر SQLite"),
    EDITOR("محرر الأكواد"),
}

enum class HubSection(val label: String) {
    MENU("القائمة"),
    CHALLENGES("التحديات"),
    GENERATOR("مولد المشاريع"),
    GLOSSARY("القاموس العراقي"),
    ANALYTICS("الذكاء التعليمي"),
    SETTINGS("الإعدادات"),
}

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val prefs = PreferencesRepository(application)
    private val sqlEngine = SqlSandboxEngine(application)
    private val aiRepository: AiRepository = PlaceholderAiRepository()

    // Navigation State
    private val _currentTab = MutableStateFlow(AppTab.HOME)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    private val _selectedCourseId = MutableStateFlow<String?>(null)
    val selectedCourseId: StateFlow<String?> = _selectedCourseId.asStateFlow()

    private val _selectedTrackId = MutableStateFlow<String?>(null)
    val selectedTrackId: StateFlow<String?> = _selectedTrackId.asStateFlow()

    private val _studioSubTab = MutableStateFlow(StudioSubTab.WEB)
    val studioSubTab: StateFlow<StudioSubTab> = _studioSubTab.asStateFlow()

    private val _hubSection = MutableStateFlow(HubSection.MENU)
    val hubSection: StateFlow<HubSection> = _hubSection.asStateFlow()

    // Preferences
    val isDarkTheme: StateFlow<Boolean> = prefs.isDarkTheme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val codeFontSize: StateFlow<Int> = prefs.codeFontSize
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 13)

    val lastCourseId: StateFlow<String> = prefs.lastCourseId
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "python")

    // Room Flows
    val profile: StateFlow<UserProfileEntity> = db.userProfileDao().observe()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProfileEntity())
        .let { flow ->
            val mapped = MutableStateFlow(UserProfileEntity())
            viewModelScope.launch {
                flow.collect { if (it != null) mapped.value = it }
            }
            mapped.asStateFlow()
        }

    val lessonProgress: StateFlow<List<LessonProgressEntity>> = db.lessonProgressDao().observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studioProjects: StateFlow<List<StudioProjectEntity>> = db.studioProjectDao().observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val sqlHistory: StateFlow<List<SqlHistoryEntity>> = db.sqlHistoryDao().observeRecent()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val challengeAttempts: StateFlow<List<ChallengeAttemptEntity>> = db.challengeAttemptDao().observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val masteredTerms: StateFlow<List<MasteredTermEntity>> = db.masteredTermDao().observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Active AI Mode + Messages
    private val _selectedAiModeId = MutableStateFlow(aiAssistantModes.first().id)
    val selectedAiModeId: StateFlow<String> = _selectedAiModeId.asStateFlow()

    val aiMessages: StateFlow<List<AiChatMessageEntity>> = _selectedAiModeId
        .flatMapLatest { modeId -> db.aiChatDao().observeByMode(modeId) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _aiSending = MutableStateFlow(false)
    val aiSending: StateFlow<Boolean> = _aiSending.asStateFlow()

    // Studio Editor State
    private val _activeProjectId = MutableStateFlow<Long?>(null)
    val activeProjectId: StateFlow<Long?> = _activeProjectId.asStateFlow()

    val activeSnapshots: StateFlow<List<ProjectSnapshotEntity>> = _activeProjectId
        .flatMapLatest { pid ->
            if (pid == null) MutableStateFlow(emptyList()) else db.projectSnapshotDao().observeForProject(pid)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _editorCode = MutableStateFlow(studioStarterTemplates.first().third)
    val editorCode: StateFlow<String> = _editorCode.asStateFlow()

    private val _editorLanguage = MutableStateFlow("HTML")
    val editorLanguage: StateFlow<String> = _editorLanguage.asStateFlow()

    private val _analysisReport = MutableStateFlow<CodeAnalysisReport?>(null)
    val analysisReport: StateFlow<CodeAnalysisReport?> = _analysisReport.asStateFlow()

    private val _diffLines = MutableStateFlow<List<DiffLine>>(emptyList())
    val diffLines: StateFlow<List<DiffLine>> = _diffLines.asStateFlow()

    // Web Live Lab State
    private val _webCode = MutableStateFlow(studioStarterTemplates.first().third)
    val webCode: StateFlow<String> = _webCode.asStateFlow()

    private val _webRenderVersion = MutableStateFlow(1)
    val webRenderVersion: StateFlow<Int> = _webRenderVersion.asStateFlow()

    // SQLite Live Lab State
    private val _sqlInput = MutableStateFlow(studioStarterTemplates[1].third)
    val sqlInput: StateFlow<String> = _sqlInput.asStateFlow()

    private val _sqlResult = MutableStateFlow<SqlExecutionResult?>(null)
    val sqlResult: StateFlow<SqlExecutionResult?> = _sqlResult.asStateFlow()

    private val _sqlSchema = MutableStateFlow<List<SqlTableSchema>>(emptyList())
    val sqlSchema: StateFlow<List<SqlTableSchema>> = _sqlSchema.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    init {
        viewModelScope.launch {
            if (db.userProfileDao().getOnce() == null) {
                db.userProfileDao().upsert(UserProfileEntity())
            }
            refreshSqlSchema()
            seedInitialProjectsIfNeeded()
        }
    }

    private suspend fun seedInitialProjectsIfNeeded() {
        val firstRunKey = "seeded_starters_done"
        val sp = getApplication<Application>().getSharedPreferences("icu_meta", 0)
        if (!sp.getBoolean(firstRunKey, false)) {
            studioStarterTemplates.forEach { (name, lang, code) ->
                db.studioProjectDao().insert(
                    StudioProjectEntity(
                        name = name,
                        language = lang,
                        category = "قالب تعليمي",
                        description = "مشروع جاهز للتجربة والتعديل داخل الاستوديو.",
                        code = code,
                        isPortfolio = false,
                    )
                )
            }
            sp.edit().putBoolean(firstRunKey, true).apply()
        }
    }

    // Navigation actions
    fun selectTab(tab: AppTab) {
        _currentTab.value = tab
    }

    fun openCourse(courseId: String) {
        _selectedTrackId.value = null
        _selectedCourseId.value = courseId
        _currentTab.value = AppTab.ACADEMY
        viewModelScope.launch { prefs.setLastCourseId(courseId) }
    }

    fun closeCourse() {
        _selectedCourseId.value = null
    }

    fun openTrack(trackId: String) {
        _selectedCourseId.value = null
        _selectedTrackId.value = trackId
        _currentTab.value = AppTab.ACADEMY
    }

    fun closeTrack() {
        _selectedTrackId.value = null
    }

    fun openStudio(subTab: StudioSubTab, preloadCode: String? = null, preloadLang: String? = null) {
        _studioSubTab.value = subTab
        when (subTab) {
            StudioSubTab.WEB -> if (preloadCode != null) {
                _webCode.value = preloadCode
                _webRenderVersion.value += 1
            }
            StudioSubTab.SQL -> if (preloadCode != null) {
                _sqlInput.value = preloadCode
                runSqlQuery(preloadCode)
            }
            StudioSubTab.EDITOR -> if (preloadCode != null) {
                _editorCode.value = preloadCode
                if (preloadLang != null) _editorLanguage.value = preloadLang
                _analysisReport.value = CodeAnalyzer.analyze(preloadCode, _editorLanguage.value)
            }
        }
        _currentTab.value = AppTab.STUDIO
    }

    fun setStudioSubTab(tab: StudioSubTab) {
        _studioSubTab.value = tab
        if (tab == StudioSubTab.SQL && _sqlSchema.value.isEmpty()) {
            refreshSqlSchema()
        }
    }

    fun openHubSection(section: HubSection) {
        _currentTab.value = AppTab.HUB
        _hubSection.value = section
    }

    fun consumeToast() {
        _toastMessage.value = null
    }

    private fun showToast(msg: String) {
        _toastMessage.value = msg
    }

    // Theme & Preferences
    fun toggleDarkTheme(dark: Boolean) {
        viewModelScope.launch { prefs.setDarkTheme(dark) }
    }

    fun setCodeFontSize(sp: Int) {
        viewModelScope.launch { prefs.setCodeFontSize(sp) }
    }

    fun updateProfileName(newName: String) {
        val trimmed = newName.trim()
        if (trimmed.isEmpty()) return
        viewModelScope.launch {
            val current = db.userProfileDao().getOnce() ?: UserProfileEntity()
            db.userProfileDao().upsert(current.copy(displayName = trimmed))
            showToast("تم تحديث الاسم محلياً.")
        }
    }

    // Progress & XP
    fun markLessonCompleted(courseId: String, lessonIndex: Int, quizScore: Int) {
        viewModelScope.launch {
            val key = "$courseId:$lessonIndex"
            val existing = lessonProgress.value.find { it.lessonKey == key }
            val wasCompleted = existing?.completed == true
            db.lessonProgressDao().upsert(
                LessonProgressEntity(
                    lessonKey = key,
                    courseId = courseId,
                    completed = true,
                    downloadedOffline = existing?.downloadedOffline ?: true,
                    quizScore = maxOf(existing?.quizScore ?: 0, quizScore),
                )
            )
            if (!wasCompleted) {
                awardXp(50 + quizScore * 10)
                showToast("عاشت إيدك! كملت الدرس وربحت ${50 + quizScore * 10} XP.")
            }
        }
    }

    fun toggleCourseOfflineDownload(courseId: String) {
        viewModelScope.launch {
            val course = allLanguageCourses.find { it.id == courseId } ?: return@launch
            val currentItems = lessonProgress.value.filter { it.courseId == courseId }
            val allDownloaded = course.lessons.indices.all { idx ->
                currentItems.find { it.lessonKey == "$courseId:$idx" }?.downloadedOffline == true
            }
            val target = !allDownloaded
            course.lessons.indices.forEach { idx ->
                val key = "$courseId:$idx"
                val prev = currentItems.find { it.lessonKey == key }
                db.lessonProgressDao().upsert(
                    LessonProgressEntity(
                        lessonKey = key,
                        courseId = courseId,
                        completed = prev?.completed ?: false,
                        downloadedOffline = target,
                        quizScore = prev?.quizScore ?: 0,
                    )
                )
            }
            showToast(if (target) "تم حفظ دورة ${course.name} للعمل أوفلاين." else "تم إزالة علامة التحميل المحلي للدورة.")
        }
    }

    private suspend fun awardXp(amount: Int) {
        val current = db.userProfileDao().getOnce() ?: UserProfileEntity()
        val today = System.currentTimeMillis() / 86_400_000L
        val nextStreak = when {
            current.lastStudyEpochDay == today -> current.streakDays
            current.lastStudyEpochDay == today - 1L -> current.streakDays + 1
            else -> 1
        }
        db.userProfileDao().upsert(
            current.copy(
                totalXp = current.totalXp + amount,
                streakDays = nextStreak,
                lastStudyEpochDay = today,
            )
        )
    }

    // Studio & Web & SQL
    fun updateWebCode(code: String) {
        _webCode.value = code
    }

    fun triggerWebRender() {
        _webRenderVersion.value += 1
    }

    fun updateSqlInput(sql: String) {
        _sqlInput.value = sql
    }

    fun refreshSqlSchema() {
        viewModelScope.launch {
            _sqlSchema.value = sqlEngine.getSchema()
        }
    }

    fun runSqlQuery(sql: String = _sqlInput.value) {
        viewModelScope.launch {
            val res = sqlEngine.execute(sql)
            _sqlResult.value = res
            _sqlSchema.value = res.tables
            db.sqlHistoryDao().insert(
                SqlHistoryEntity(
                    queryText = sql.trim(),
                    succeeded = res.success,
                    summary = res.message,
                )
            )
            if (res.success) awardXp(5)
        }
    }

    fun resetSqlSandbox() {
        viewModelScope.launch {
            val res = sqlEngine.resetSandbox()
            _sqlResult.value = res
            _sqlSchema.value = res.tables
            showToast("تمت إعادة ضبط قاعدة بيانات SQLite التجريبية.")
        }
    }

    fun updateEditorCode(code: String) {
        _editorCode.value = code
    }

    fun updateEditorLanguage(lang: String) {
        _editorLanguage.value = lang
    }

    fun runCodeAnalysis() {
        val report = CodeAnalyzer.analyze(_editorCode.value, _editorLanguage.value)
        _analysisReport.value = report
        showToast("درجة جودة الكود: ${report.qualityScore}/100")
    }

    fun formatEditorCode() {
        _editorCode.value = CodeAnalyzer.formatCode(_editorCode.value, _editorLanguage.value)
        showToast("تم تنسيق الكود تلقائياً.")
    }

    fun loadProjectIntoEditor(project: StudioProjectEntity) {
        _activeProjectId.value = project.id
        _editorCode.value = project.code
        _editorLanguage.value = project.language
        _analysisReport.value = CodeAnalyzer.analyze(project.code, project.language)
        _diffLines.value = emptyList()
    }

    fun saveNewProject(name: String, language: String, category: String, description: String, code: String, isPortfolio: Boolean = false) {
        viewModelScope.launch {
            val id = db.studioProjectDao().insert(
                StudioProjectEntity(
                    name = name.ifBlank { "مشروع $language جديد" },
                    language = language,
                    category = category,
                    description = description,
                    code = code,
                    isPortfolio = isPortfolio,
                )
            )
            _activeProjectId.value = id
            _editorCode.value = code
            _editorLanguage.value = language
            awardXp(25)
            showToast("تم حفظ المشروع في الاستوديو المحلي.")
        }
    }

    fun saveActiveProjectChanges() {
        val pid = _activeProjectId.value ?: return
        viewModelScope.launch {
            val existing = db.studioProjectDao().getById(pid) ?: return@launch
            db.studioProjectDao().update(
                existing.copy(
                    code = _editorCode.value,
                    language = _editorLanguage.value,
                    updatedAt = System.currentTimeMillis(),
                )
            )
            showToast("تم تحديث وحفظ المشروع.")
        }
    }

    fun deleteProject(projectId: Long) {
        viewModelScope.launch {
            db.studioProjectDao().deleteById(projectId)
            if (_activeProjectId.value == projectId) _activeProjectId.value = null
            showToast("تم حذف المشروع.")
        }
    }

    fun saveSnapshot(label: String) {
        val pid = _activeProjectId.value ?: run {
            showToast("احفظ أو اختر مشروع أولاً حتى تاخذ نسخة (Snapshot).")
            return
        }
        viewModelScope.launch {
            db.projectSnapshotDao().insert(
                ProjectSnapshotEntity(
                    projectId = pid,
                    label = label.ifBlank { "نسخة ${System.currentTimeMillis() % 10000}" },
                    code = _editorCode.value,
                )
            )
            showToast("تم حفظ نسخة من الكود للمقارنة.")
        }
    }

    fun compareWithSnapshot(snapshot: ProjectSnapshotEntity) {
        _diffLines.value = CodeAnalyzer.computeDiff(snapshot.code, _editorCode.value)
    }

    fun clearDiff() {
        _diffLines.value = emptyList()
    }

    fun saveBlueprintAsProject(blueprint: ProjectBlueprint) {
        saveNewProject(
            name = blueprint.title,
            language = blueprint.language,
            category = blueprint.domain,
            description = blueprint.ideaIraqi,
            code = blueprint.starterCode,
            isPortfolio = true,
        )
        when (blueprint.language.uppercase()) {
            "HTML" -> openStudio(StudioSubTab.WEB, blueprint.starterCode, "HTML")
            "SQL" -> openStudio(StudioSubTab.SQL, blueprint.starterCode, "SQL")
            else -> openStudio(StudioSubTab.EDITOR, blueprint.starterCode, blueprint.language)
        }
    }

    // AI Center
    fun selectAiMode(modeId: String) {
        _selectedAiModeId.value = modeId
    }

    fun sendAiMessage(promptText: String) {
        val trimmed = promptText.trim()
        if (trimmed.isEmpty() || _aiSending.value) return
        val mode = aiAssistantModes.find { it.id == _selectedAiModeId.value } ?: aiAssistantModes.first()
        viewModelScope.launch {
            _aiSending.value = true
            try {
                db.aiChatDao().insert(
                    AiChatMessageEntity(
                        modeId = mode.id,
                        isUser = true,
                        content = trimmed,
                        isPlaceholder = false,
                    )
                )
                val reply = aiRepository.sendMessage(mode.id, mode.title, trimmed)
                db.aiChatDao().insert(
                    AiChatMessageEntity(
                        modeId = mode.id,
                        isUser = false,
                        content = reply.text,
                        isPlaceholder = reply.isPlaceholder,
                    )
                )
            } finally {
                _aiSending.value = false
            }
        }
    }

    fun clearCurrentAiChat() {
        viewModelScope.launch {
            db.aiChatDao().clearMode(_selectedAiModeId.value)
        }
    }

    // Challenges & Glossary
    fun submitChallenge(challenge: ChallengeItem, correctAnswers: Int) {
        viewModelScope.launch {
            val max = challenge.questions.size
            val ratio = if (max > 0) correctAnswers.toFloat() / max else 0f
            val xp = (challenge.xpReward * ratio).toInt().coerceAtLeast(20)
            db.challengeAttemptDao().insert(
                ChallengeAttemptEntity(
                    challengeId = challenge.id,
                    title = challenge.title,
                    category = challenge.category,
                    score = correctAnswers,
                    maxScore = max,
                    xpEarned = xp,
                )
            )
            awardXp(xp)
            showToast("أكملت التحدي! النتيجة $correctAnswers/$max — ربحت $xp XP.")
        }
    }

    fun toggleMasteredTerm(termId: String) {
        viewModelScope.launch {
            val exists = masteredTerms.value.any { it.termId == termId }
            if (exists) {
                db.masteredTermDao().delete(termId)
            } else {
                db.masteredTermDao().insert(MasteredTermEntity(termId = termId))
                awardXp(10)
            }
        }
    }

    fun resetAllLocalProgress() {
        viewModelScope.launch {
            db.lessonProgressDao().clearAll()
            db.sqlHistoryDao().clearAll()
            db.userProfileDao().upsert(UserProfileEntity())
            showToast("تمت إعادة ضبط سجل التقدم المحلي.")
        }
    }
}
