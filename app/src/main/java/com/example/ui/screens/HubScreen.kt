package com.example.ui.screens

import android.speech.tts.TextToSpeech
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.catalog.allLanguageCourses
import com.example.data.catalog.dailyChallenges
import com.example.data.catalog.iraqiGlossaryTerms
import com.example.data.catalog.projectBlueprints
import com.example.data.db.ChallengeAttemptEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.MasteredTermEntity
import com.example.data.db.UserProfileEntity
import com.example.data.model.ChallengeItem
import com.example.data.model.ProjectBlueprint
import com.example.ui.HubSection
import com.example.ui.components.StatusBadge
import com.example.ui.components.SyntaxCodeBlock
import com.example.ui.theme.BabylonGold
import com.example.ui.theme.EmeraldVerified
import java.util.Locale

@Composable
fun HubScreen(
    section: HubSection,
    profile: UserProfileEntity,
    progressList: List<LessonProgressEntity>,
    attempts: List<ChallengeAttemptEntity>,
    masteredTerms: List<MasteredTermEntity>,
    isDarkTheme: Boolean,
    codeFontSize: Int,
    onSelectSection: (HubSection) -> Unit,
    onSubmitChallenge: (ChallengeItem, Int) -> Unit,
    onSaveBlueprint: (ProjectBlueprint) -> Unit,
    onToggleMasteredTerm: (String) -> Unit,
    onToggleTheme: (Boolean) -> Unit,
    onFontSizeChange: (Int) -> Unit,
    onUpdateName: (String) -> Unit,
    onResetProgress: () -> Unit,
) {
    if (section != HubSection.MENU) {
        BackHandler { onSelectSection(HubSection.MENU) }
    }

    when (section) {
        HubSection.MENU -> HubMenu(
            xp = profile.totalXp,
            masteredCount = masteredTerms.size,
            challengesDone = attempts.size,
            onSelectSection = onSelectSection,
        )
        HubSection.CHALLENGES -> ChallengesView(
            attempts = attempts,
            onBack = { onSelectSection(HubSection.MENU) },
            onSubmit = onSubmitChallenge,
        )
        HubSection.GENERATOR -> ProjectGeneratorView(
            codeFontSize = codeFontSize,
            onBack = { onSelectSection(HubSection.MENU) },
            onSaveBlueprint = onSaveBlueprint,
        )
        HubSection.GLOSSARY -> IraqiGlossaryView(
            masteredTerms = masteredTerms,
            codeFontSize = codeFontSize,
            onBack = { onSelectSection(HubSection.MENU) },
            onToggleMastered = onToggleMasteredTerm,
        )
        HubSection.ANALYTICS -> AnalyticsView(
            profile = profile,
            progressList = progressList,
            attempts = attempts,
            masteredCount = masteredTerms.size,
            onBack = { onSelectSection(HubSection.MENU) },
        )
        HubSection.SETTINGS -> SettingsView(
            profile = profile,
            isDarkTheme = isDarkTheme,
            codeFontSize = codeFontSize,
            onBack = { onSelectSection(HubSection.MENU) },
            onToggleTheme = onToggleTheme,
            onFontSizeChange = onFontSizeChange,
            onUpdateName = onUpdateName,
            onResetProgress = onResetProgress,
        )
    }
}

@Composable
private fun HubMenu(
    xp: Int,
    masteredCount: Int,
    challengesDone: Int,
    onSelectSection: (HubSection) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text("مركز الأدوات والنمو", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
            Text("مسابقات، مولّد مشاريع، قاموس ناطق، وتحليلات تقدمك", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            HubCard("التحديات والمسابقات الذكية", "أتممت $challengesDone تحديات • نقاطك الحالية $xp XP", Icons.Rounded.EmojiEvents, Color(0xFFF43F5E), "hub_challenges") {
                onSelectSection(HubSection.CHALLENGES)
            }
        }
        item {
            HubCard("مولّد المشاريع وبناء Portfolio", "اختار المجال والمستوى واحفظ المشروع مباشرة بالاستوديو", Icons.Rounded.RocketLaunch, Color(0xFFA78BFA), "hub_generator") {
                onSelectSection(HubSection.GENERATOR)
            }
        }
        item {
            HubCard("قاموس المصطلحات العراقية الناطق", "أتقنت $masteredCount من ${iraqiGlossaryTerms.size} مصطلح • مع نطق صوتي", Icons.Rounded.MenuBook, EmeraldVerified, "hub_glossary") {
                onSelectSection(HubSection.GLOSSARY)
            }
        }
        item {
            HubCard("الذكاء التعليمي الشخصي", "تحليل مستواك، نقاط القوة والضعف، ومخطط الإنجاز", Icons.Rounded.Insights, Color(0xFF22D3EE), "hub_analytics") {
                onSelectSection(HubSection.ANALYTICS)
            }
        }
        item {
            HubCard("الإعدادات وحالة المنظومة", "المظهر الداكن/الفاتح، حجم خط الكود، والعمل أوفلاين", Icons.Rounded.Settings, BabylonGold, "hub_settings") {
                onSelectSection(HubSection.SETTINGS)
            }
        }
    }
}

@Composable
private fun HubCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        color = MaterialTheme.colorScheme.surfaceContainer,
    ) {
        Row(
            modifier = Modifier
                .border(1.dp, accent.copy(alpha = 0.28f), RoundedCornerShape(20.dp))
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(accent.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(24.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun SubHeader(title: String, onBack: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        IconButton(onClick = onBack, modifier = Modifier.testTag("hub_back_button")) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "رجوع")
        }
        Text(title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
    }
}

@Composable
private fun ChallengesView(
    attempts: List<ChallengeAttemptEntity>,
    onBack: () -> Unit,
    onSubmit: (ChallengeItem, Int) -> Unit,
) {
    var active by remember { mutableStateOf<ChallengeItem?>(null) }
    var qIndex by remember { mutableIntStateOf(0) }
    var selectedOpt by remember { mutableStateOf<Int?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    val running = active
    if (running != null) {
        val question = running.questions[qIndex]
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { SubHeader(running.title) { active = null } }
            if (!finished) {
                item {
                    Text("سؤال ${qIndex + 1} من ${running.questions.size}", color = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { (qIndex + 1).toFloat() / running.questions.size },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(99.dp)),
                    )
                }
                item {
                    Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(question.question, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            question.options.forEachIndexed { idx, opt ->
                                Surface(
                                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { selectedOpt = idx },
                                    color = if (selectedOpt == idx) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                                ) {
                                    Text(opt, modifier = Modifier.padding(14.dp))
                                }
                            }
                            Button(
                                onClick = {
                                    if (selectedOpt == question.correctIndex) correctCount++
                                    if (qIndex < running.questions.lastIndex) {
                                        qIndex++
                                        selectedOpt = null
                                    } else {
                                        finished = true
                                        onSubmit(running, correctCount)
                                    }
                                },
                                enabled = selectedOpt != null,
                                modifier = Modifier.fillMaxWidth().height(48.dp),
                            ) { Text(if (qIndex < running.questions.lastIndex) "السؤال التالي" else "إنهاء التحدي") }
                        }
                    }
                }
            } else {
                item {
                    Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), color = EmeraldVerified.copy(alpha = 0.14f)) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = BabylonGold, modifier = Modifier.size(48.dp))
                            Text("أنهيت التحدي!", style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold))
                            Text("نتيجتك: $correctCount / ${running.questions.size}", style = MaterialTheme.typography.titleLarge)
                            Button(onClick = { active = null }) { Text("العودة للتحديات") }
                        }
                    }
                }
            }
        }
        return
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { SubHeader("التحديات والمسابقات الذكية", onBack) }
        items(dailyChallenges, key = { it.id }) { ch ->
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(ch.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        StatusBadge("+${ch.xpReward} XP", BabylonGold)
                    }
                    Text(ch.descriptionIraqi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${ch.questions.size} أسئلة • ${ch.difficulty}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Button(onClick = {
                            active = ch
                            qIndex = 0
                            selectedOpt = null
                            correctCount = 0
                            finished = false
                        }) { Text("ابدأ") }
                    }
                }
            }
        }
        if (attempts.isNotEmpty()) {
            item { Text("سجل نتائجك الأخيرة", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)) }
            items(attempts.take(6), key = { it.id }) { att ->
                Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                    Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(att.title, style = MaterialTheme.typography.bodyMedium)
                        Text("${att.score}/${att.maxScore} (+${att.xpEarned} XP)", color = EmeraldVerified, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProjectGeneratorView(
    codeFontSize: Int,
    onBack: () -> Unit,
    onSaveBlueprint: (ProjectBlueprint) -> Unit,
) {
    var selectedDomain by remember { mutableStateOf("الكل") }
    val domains = listOf("الكل", "تطوير الويب", "قواعد البيانات", "تطبيقات الهاتف", "الذكاء والبيانات")
    val filtered = remember(selectedDomain) {
        projectBlueprints.filter { selectedDomain == "الكل" || it.domain == selectedDomain }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item { SubHeader("مولّد المشاريع الذكي", onBack) }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                domains.forEach { d ->
                    FilterChip(selected = selectedDomain == d, onClick = { selectedDomain = d }, label = { Text(d) })
                }
            }
        }
        items(filtered, key = { it.id }) { bp ->
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(bp.title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), modifier = Modifier.weight(1f))
                        StatusBadge("${bp.language} • ${bp.level}", Color(0xFFA78BFA))
                    }
                    Text(bp.ideaIraqi, style = MaterialTheme.typography.bodyMedium)
                    Text("المتطلبات:", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    bp.requirements.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
                    Text("هيكل الملفات: ${bp.fileStructure.joinToString(" | ")}", style = MaterialTheme.typography.labelSmall, color = BabylonGold)
                    SyntaxCodeBlock(code = bp.starterCode, language = bp.language, fontSizeSp = codeFontSize)
                    Button(
                        onClick = { onSaveBlueprint(bp) },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                    ) { Text("احفظ في Portfolio وافتحه بالاستوديو") }
                }
            }
        }
    }
}

@Composable
private fun IraqiGlossaryView(
    masteredTerms: List<MasteredTermEntity>,
    codeFontSize: Int,
    onBack: () -> Unit,
    onToggleMastered: (String) -> Unit,
) {
    val context = LocalContext.current
    var query by remember { mutableStateOf("") }
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }

    DisposableEffect(context) {
        val engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("ar")
            }
        }
        tts = engine
        onDispose { engine.shutdown() }
    }

    val filtered = remember(query) {
        val q = query.trim()
        iraqiGlossaryTerms.filter {
            q.isEmpty() || it.englishTerm.contains(q, true) || it.arabicTerm.contains(q, true) || it.iraqiExplanation.contains(q, true)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { SubHeader("القاموس العراقي الناطق", onBack) }
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("ابحث عن مصطلح مثل Loop أو API...") },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
            )
        }
        items(filtered, key = { it.id }) { term ->
            val mastered = masteredTerms.any { it.termId == term.id }
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${term.arabicTerm} (${term.englishTerm})", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            Text(term.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        IconButton(onClick = {
                            tts?.speak("${term.arabicTerm}. ${term.iraqiExplanation}", TextToSpeech.QUEUE_FLUSH, null, term.id)
                        }) {
                            Icon(Icons.Rounded.VolumeUp, contentDescription = "تشغيل الشرح الصوتي", tint = Color(0xFF22D3EE))
                        }
                        IconButton(onClick = { onToggleMastered(term.id) }) {
                            Icon(
                                Icons.Rounded.CheckCircle,
                                contentDescription = "أتقنت المصطلح",
                                tint = if (mastered) EmeraldVerified else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                    Text(term.iraqiExplanation, style = MaterialTheme.typography.bodyMedium)
                    Text("بالمثال اليومي: ${term.realLifeAnalogy}", style = MaterialTheme.typography.bodySmall, color = BabylonGold)
                    SyntaxCodeBlock(code = term.codeExample, language = "EX", fontSizeSp = codeFontSize)
                }
            }
        }
    }
}

@Composable
private fun AnalyticsView(
    profile: UserProfileEntity,
    progressList: List<LessonProgressEntity>,
    attempts: List<ChallengeAttemptEntity>,
    masteredCount: Int,
    onBack: () -> Unit,
) {
    val totalLessons = allLanguageCourses.sumOf { it.lessons.size }
    val doneLessons = progressList.count { it.completed }
    val categoryProgress = remember(progressList) {
        allLanguageCourses.groupBy { it.category }.map { (cat, courses) ->
            val max = courses.sumOf { it.lessons.size }.coerceAtLeast(1)
            val ids = courses.map { it.id }.toSet()
            val done = progressList.count { it.courseId in ids && it.completed }
            Triple(cat, done, max)
        }
    }
    val weakest = categoryProgress.minByOrNull { it.second.toFloat() / it.third }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item { SubHeader("الذكاء التعليمي الشخصي", onBack) }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("ملخص مستواك الفعلي", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                    Text("النقاط: ${profile.totalXp} XP • الدروس المكتملة: $doneLessons/$totalLessons • التحديات: ${attempts.size} • المصطلحات المتقنة: $masteredCount")
                    val primaryColor = MaterialTheme.colorScheme.primary
                    Canvas(modifier = Modifier.fillMaxWidth().height(110.dp).padding(top = 6.dp)) {
                        val barCount = categoryProgress.size.coerceAtLeast(1)
                        val gap = 18f
                        val barW = ((size.width - gap * (barCount - 1)) / barCount).coerceAtLeast(24f)
                        categoryProgress.forEachIndexed { idx, (_, done, max) ->
                            val ratio = (done.toFloat() / max).coerceIn(0.08f, 1f)
                            val h = size.height * ratio
                            drawRoundRect(
                                color = primaryColor.copy(alpha = 0.18f),
                                topLeft = Offset(idx * (barW + gap), 0f),
                                size = Size(barW, size.height),
                                cornerRadius = CornerRadius(14f, 14f),
                            )
                            drawRoundRect(
                                color = primaryColor,
                                topLeft = Offset(idx * (barW + gap), size.height - h),
                                size = Size(barW, h),
                                cornerRadius = CornerRadius(14f, 14f),
                            )
                        }
                    }
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("تقدمك حسب التخصص", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                    categoryProgress.forEach { (cat, done, max) ->
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(cat, style = MaterialTheme.typography.bodySmall)
                                Text("$done / $max", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                            LinearProgressIndicator(
                                progress = { done.toFloat() / max },
                                modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(99.dp)),
                            )
                        }
                    }
                }
            }
        }
        if (weakest != null) {
            item {
                Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), color = BabylonGold.copy(alpha = 0.14f)) {
                    Text(
                        "توصية خطتك القادمة: ركّز هذا الأسبوع على مجال «${weakest.first}» حتى توازن مهاراتك.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = BabylonGold,
                        modifier = Modifier.padding(14.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsView(
    profile: UserProfileEntity,
    isDarkTheme: Boolean,
    codeFontSize: Int,
    onBack: () -> Unit,
    onToggleTheme: (Boolean) -> Unit,
    onFontSizeChange: (Int) -> Unit,
    onUpdateName: (String) -> Unit,
    onResetProgress: () -> Unit,
) {
    var nameInput by remember(profile.displayName) { mutableStateOf(profile.displayName) }
    var showResetDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item { SubHeader("الإعدادات وحالة المنظومة", onBack) }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        label = { Text("اسم المتعلم") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Button(onClick = { onUpdateName(nameInput) }, modifier = Modifier.fillMaxWidth()) {
                        Text("حفظ الاسم")
                    }
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text("الوضع الداكن (Dark Mode)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                            Text("مريح للعين أثناء القراءة والبرمجة", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(checked = isDarkTheme, onCheckedChange = onToggleTheme)
                    }
                    Column {
                        Text("حجم خط الأكواد: ${codeFontSize}sp", style = MaterialTheme.typography.titleSmall)
                        Slider(
                            value = codeFontSize.toFloat(),
                            onValueChange = { onFontSizeChange(it.toInt()) },
                            valueRange = 11f..19f,
                            steps = 7,
                        )
                    }
                }
            }
        }
        item {
            Surface(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("حالة المحركات والشفافية الهندسية", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                    Text("• الأكاديمية (25 لغة + 10 مسارات): تعمل محلياً 100%", style = MaterialTheme.typography.bodySmall, color = EmeraldVerified)
                    Text("• مختبر SQLite: تنفيذ حقيقي على SQLiteDatabase معزول", style = MaterialTheme.typography.bodySmall, color = EmeraldVerified)
                    Text("• مختبر الويب HTML/CSS/JS: معاينة حية بـ WebView معزول", style = MaterialTheme.typography.bodySmall, color = EmeraldVerified)
                    Text("• القاموس الناطق: يعمل عبر Android TextToSpeech", style = MaterialTheme.typography.bodySmall, color = EmeraldVerified)
                    Text("• Gemini AI والمزامنة السحابية: غير مفعّلة حالياً (تتطلب تفعيل Firebase)", style = MaterialTheme.typography.bodySmall, color = BabylonGold)
                }
            }
        }
        item {
            OutlinedButton(
                onClick = { showResetDialog = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
            ) {
                Text("إعادة ضبط سجل التقدم المحلي")
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("تأكيد إعادة الضبط") },
            text = { Text("راح ينمسح سجل الدروس المكتملة والنقاط المحلية، وتبقى المشاريع المحفوظة كما هي.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                ) { Text("نعم، أعد الضبط") }
            },
            dismissButton = { TextButton(onClick = { showResetDialog = false }) { Text("إلغاء") } },
        )
    }
}
