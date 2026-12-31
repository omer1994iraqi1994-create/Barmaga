package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.DownloadForOffline
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.allLanguageCourses
import com.example.data.catalog.engineeringTracks
import com.example.data.db.LessonProgressEntity
import com.example.data.model.EngineeringTrack
import com.example.data.model.ExecutionSupport
import com.example.data.model.LanguageCourse
import com.example.ui.StudioSubTab
import com.example.ui.components.HeroBannerImage
import com.example.ui.components.StatusBadge
import com.example.ui.components.SyntaxCodeBlock
import com.example.ui.theme.BabylonGold
import com.example.ui.theme.EmeraldVerified

@Composable
fun AcademyScreen(
    selectedCourseId: String?,
    selectedTrackId: String?,
    progressList: List<LessonProgressEntity>,
    studentName: String,
    codeFontSize: Int,
    onSelectCourse: (String) -> Unit,
    onCloseCourse: () -> Unit,
    onSelectTrack: (String) -> Unit,
    onCloseTrack: () -> Unit,
    onCompleteLesson: (String, Int, Int) -> Unit,
    onToggleOffline: (String) -> Unit,
    onTryInStudio: (StudioSubTab, String, String) -> Unit,
) {
    val activeCourse = remember(selectedCourseId) { allLanguageCourses.find { it.id == selectedCourseId } }
    val activeTrack = remember(selectedTrackId) { engineeringTracks.find { it.id == selectedTrackId } }

    if (activeCourse != null) {
        CourseDetailScreen(
            course = activeCourse,
            progressList = progressList.filter { it.courseId == activeCourse.id },
            studentName = studentName,
            codeFontSize = codeFontSize,
            onBack = onCloseCourse,
            onCompleteLesson = onCompleteLesson,
            onToggleOffline = { onToggleOffline(activeCourse.id) },
            onTryInStudio = onTryInStudio,
        )
        return
    }

    if (activeTrack != null) {
        TrackDetailScreen(
            track = activeTrack,
            codeFontSize = codeFontSize,
            onBack = onCloseTrack,
        )
        return
    }

    var mode by remember { mutableIntStateOf(0) } // 0 = 25 Languages, 1 = 10 Tracks
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("الكل") }
    val categories = listOf("الكل", "موبايل وويب", "بيانات وذكاء", "أنظمة وأداء", "أمن وإدارة")

    val filteredCourses = remember(query, selectedCategory) {
        allLanguageCourses.filter { c ->
            val matchCat = selectedCategory == "الكل" || c.category == selectedCategory
            val q = query.trim()
            val matchQ = q.isEmpty() || c.name.contains(q, true) || c.arabicName.contains(q, true) || c.taglineIraqi.contains(q, true)
            matchCat && matchQ
        }
    }

    val filteredTracks = remember(query) {
        engineeringTracks.filter { t ->
            val q = query.trim()
            q.isEmpty() || t.title.contains(q, true) || t.englishSubtitle.contains(q, true) || t.descriptionIraqi.contains(q, true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            HeroBannerImage(
                resId = R.drawable.img_academy_banner_1798729070370,
                contentDescription = "Academy Banner",
                height = 140.dp,
            ) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(18.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    StatusBadge("شرح باللهجة العراقية • جاهز أوفلاين", Color(0xFF10B981))
                    Column {
                        Text(
                            "الأكاديمية الشاملة",
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = Color.White,
                        )
                        Text(
                            "25 لغة برمجة و 10 مراكز هندسة برمجيات وتكنولوجيا",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1),
                        )
                    }
                }
            }
        }

        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = mode == 0,
                    onClick = { mode = 0 },
                    shape = SegmentedButtonDefaults.itemShape(0, 2),
                    modifier = Modifier.testTag("academy_tab_languages"),
                ) { Text("لغات البرمجة (25)") }
                SegmentedButton(
                    selected = mode == 1,
                    onClick = { mode = 1 },
                    shape = SegmentedButtonDefaults.itemShape(1, 2),
                    modifier = Modifier.testTag("academy_tab_tracks"),
                ) { Text("المسارات الهندسية (10)") }
            }
        }

        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text(if (mode == 0) "ابحث عن لغة مثل Python أو SQL..." else "ابحث عن مسار مثل الأمن السيبراني...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = "مسح البحث")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().testTag("academy_search_input"),
            )
        }

        if (mode == 0) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
                        )
                    }
                }
            }
            items(filteredCourses, key = { it.id }) { course ->
                val doneCount = progressList.count { it.courseId == course.id && it.completed }
                val downloaded = progressList.any { it.courseId == course.id && it.downloadedOffline }
                val ratio = if (course.lessons.isNotEmpty()) doneCount.toFloat() / course.lessons.size else 0f
                val accent = Color(course.accentHex)

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onSelectCourse(course.id) }
                        .testTag("course_card_${course.id}"),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                ) {
                    Column(
                        modifier = Modifier
                            .border(1.dp, accent.copy(alpha = 0.25f), RoundedCornerShape(20.dp))
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(accent.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(course.badge, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold), color = accent)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(course.name, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                    Text("• ${course.arabicName}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text(
                                    course.taglineIraqi,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            IconButton(onClick = { onToggleOffline(course.id) }) {
                                Icon(
                                    imageVector = if (downloaded) Icons.Rounded.DownloadDone else Icons.Rounded.DownloadForOffline,
                                    contentDescription = "حفظ أوفلاين",
                                    tint = if (downloaded) EmeraldVerified else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            StatusBadge(
                                text = course.executionSupport.label,
                                tint = when (course.executionSupport) {
                                    ExecutionSupport.LIVE_SQL -> Color(0xFF22D3EE)
                                    ExecutionSupport.LIVE_WEB -> BabylonGold
                                    ExecutionSupport.STUDIO_EDITOR -> MaterialTheme.colorScheme.onSurfaceVariant
                                },
                            )
                            Text(
                                "${course.lessons.size} درس • ${course.totalHours} س",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        LinearProgressIndicator(
                            progress = { ratio },
                            modifier = Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(99.dp)),
                            color = accent,
                            trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                        )
                    }
                }
            }
        } else {
            items(filteredTracks, key = { it.id }) { track ->
                val accent = Color(track.accentHex)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { onSelectTrack(track.id) }
                        .testTag("track_card_${track.id}"),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                ) {
                    Column(
                        modifier = Modifier
                            .border(1.dp, accent.copy(alpha = 0.28f), RoundedCornerShape(20.dp))
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                                Text(track.englishSubtitle, style = MaterialTheme.typography.labelSmall, color = accent)
                            }
                            StatusBadge(track.categoryTag, accent)
                        }
                        Text(track.descriptionIraqi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "${track.topics.size} محاور عملية • ${track.tools.take(4).joinToString(" · ")}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CourseDetailScreen(
    course: LanguageCourse,
    progressList: List<LessonProgressEntity>,
    studentName: String,
    codeFontSize: Int,
    onBack: () -> Unit,
    onCompleteLesson: (String, Int, Int) -> Unit,
    onToggleOffline: () -> Unit,
    onTryInStudio: (StudioSubTab, String, String) -> Unit,
) {
    BackHandler { onBack() }

    var selectedLessonIndex by remember(course.id) { mutableIntStateOf(0) }
    var selectedQuizOption by remember(course.id, selectedLessonIndex) { mutableStateOf<Int?>(null) }
    var quizSubmitted by remember(course.id, selectedLessonIndex) { mutableStateOf(false) }

    val lesson = course.lessons.getOrElse(selectedLessonIndex) { course.lessons.first() }
    val accent = Color(course.accentHex)
    val completedCount = progressList.count { it.completed }
    val allDone = completedCount >= course.lessons.size
    val isCurrentDone = progressList.any { it.lessonKey == "${course.id}:$selectedLessonIndex" && it.completed }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("course_back_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "رجوع")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("${course.name} — ${course.arabicName}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    Text("${course.difficulty} • ${course.totalHours} ساعة", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                OutlinedButton(onClick = onToggleOffline) {
                    Icon(Icons.Rounded.DownloadForOffline, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("أوفلاين")
                }
            }
        }

        // Career paths
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                course.careerPaths.forEach { path -> StatusBadge(path, accent) }
                StatusBadge(course.executionSupport.label, EmeraldVerified)
            }
        }

        // Lesson selector pills
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                itemsIndexed(course.lessons) { idx, item ->
                    val done = progressList.any { it.lessonKey == "${course.id}:$idx" && it.completed }
                    FilterChip(
                        selected = idx == selectedLessonIndex,
                        onClick = { selectedLessonIndex = idx },
                        label = { Text("${idx + 1}. ${item.title}", maxLines = 1) },
                        leadingIcon = if (done) {
                            { Icon(Icons.Rounded.CheckCircle, contentDescription = "مكتمل", tint = EmeraldVerified, modifier = Modifier.size(16.dp)) }
                        } else null,
                    )
                }
            }
        }

        // Iraqi Explanation Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(lesson.title, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
                    Text(lesson.englishTopic, style = MaterialTheme.typography.labelLarge, color = accent)
                    Text(lesson.iraqiExplanation, style = MaterialTheme.typography.bodyLarge)
                    Surface(shape = RoundedCornerShape(12.dp), color = accent.copy(alpha = 0.12f)) {
                        Text(
                            text = "القاعدة الأساسية: ${lesson.keyConcept}",
                            style = MaterialTheme.typography.labelLarge,
                            color = accent,
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                        )
                    }
                }
            }
        }

        // Syntax Code Example + Real Open In Studio
        item {
            SyntaxCodeBlock(code = lesson.codeExample, language = course.name, fontSizeSp = codeFontSize)
        }
        item {
            val targetTab = when (course.executionSupport) {
                ExecutionSupport.LIVE_SQL -> StudioSubTab.SQL
                ExecutionSupport.LIVE_WEB -> StudioSubTab.WEB
                ExecutionSupport.STUDIO_EDITOR -> StudioSubTab.EDITOR
            }
            val buttonLabel = when (course.executionSupport) {
                ExecutionSupport.LIVE_SQL -> "نفّذه فعلياً بمختبر SQLite"
                ExecutionSupport.LIVE_WEB -> "اعرضه حيّاً بمختبر الويب"
                ExecutionSupport.STUDIO_EDITOR -> "افتحه بمحرر الأكواد وفحص البنية"
            }
            Button(
                onClick = { onTryInStudio(targetTab, lesson.codeExample, course.name) },
                modifier = Modifier.fillMaxWidth().height(50.dp).testTag("open_lesson_in_studio_button"),
                shape = RoundedCornerShape(14.dp),
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(buttonLabel, fontWeight = FontWeight.Bold)
            }
        }

        // Practical Exercise
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("تمرين عملي إلك", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = BabylonGold)
                    Text(lesson.exercisePrompt, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        // Scored Quiz Card
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("اختبار الدرس السريع", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                    Text(lesson.quiz.question, style = MaterialTheme.typography.bodyLarge)
                    lesson.quiz.options.forEachIndexed { idx, opt ->
                        val isSelected = selectedQuizOption == idx
                        val isCorrect = idx == lesson.quiz.correctIndex
                        val bgColor = when {
                            quizSubmitted && isCorrect -> EmeraldVerified.copy(alpha = 0.2f)
                            quizSubmitted && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                            isSelected -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { if (!quizSubmitted) selectedQuizOption = idx },
                            color = bgColor,
                        ) {
                            Text(opt, modifier = Modifier.padding(14.dp), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    if (quizSubmitted) {
                        val right = selectedQuizOption == lesson.quiz.correctIndex
                        Text(
                            text = (if (right) "بطل! إجابة صحيحة — " else "قريب، راجع الشرح — ") + lesson.quiz.iraqiExplanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (right) EmeraldVerified else MaterialTheme.colorScheme.error,
                        )
                    }
                    Button(
                        onClick = {
                            if (selectedQuizOption != null) {
                                quizSubmitted = true
                                val score = if (selectedQuizOption == lesson.quiz.correctIndex) 1 else 0
                                onCompleteLesson(course.id, selectedLessonIndex, score)
                            }
                        },
                        enabled = selectedQuizOption != null && !quizSubmitted,
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("submit_lesson_quiz_button"),
                        colors = ButtonDefaults.buttonColors(containerColor = if (isCurrentDone) EmeraldVerified else MaterialTheme.colorScheme.primary),
                    ) {
                        Text(if (isCurrentDone) "الدرس مكتمل (تم حفظ النتيجة)" else "تأكيد الإجابة وإكمال الدرس")
                    }
                }
            }
        }

        // Certificate Banner if Completed
        if (allDone) {
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.5.dp, BabylonGold, RoundedCornerShape(22.dp)),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f),
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(Icons.Rounded.WorkspacePremium, contentDescription = null, tint = BabylonGold, modifier = Modifier.size(40.dp))
                        Column {
                            Text("شهادة إكمال محلية", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = BabylonGold)
                            Text("ألف مبروك يا $studentName! أكملت جميع دروس ${course.name} بنجاح.", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TrackDetailScreen(
    track: EngineeringTrack,
    codeFontSize: Int,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    val accent = Color(track.accentHex)

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("track_back_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "رجوع")
                }
                Column {
                    Text(track.title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                    Text(track.englishSubtitle, style = MaterialTheme.typography.labelLarge, color = accent)
                }
            }
        }
        item { Text(track.descriptionIraqi, style = MaterialTheme.typography.bodyLarge) }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                track.tools.forEach { StatusBadge(it, accent) }
            }
        }
        items(track.topics) { topic ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(topic.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                    Text(topic.englishTerm, style = MaterialTheme.typography.labelSmall, color = accent)
                    Text(topic.summaryIraqi, style = MaterialTheme.typography.bodyMedium)
                    SyntaxCodeBlock(code = topic.codeOrCommand, language = "REF", fontSizeSp = codeFontSize)
                    Surface(shape = RoundedCornerShape(10.dp), color = EmeraldVerified.copy(alpha = 0.12f)) {
                        Text(
                            text = "أفضل ممارسة: ${topic.bestPractice}",
                            style = MaterialTheme.typography.bodySmall,
                            color = EmeraldVerified,
                            modifier = Modifier.fillMaxWidth().padding(10.dp),
                        )
                    }
                }
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}
