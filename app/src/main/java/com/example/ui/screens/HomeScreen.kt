package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.FolderCopy
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.allLanguageCourses
import com.example.data.catalog.engineeringTracks
import com.example.data.db.LessonProgressEntity
import com.example.data.db.UserProfileEntity
import com.example.ui.AppTab
import com.example.ui.HubSection
import com.example.ui.StudioSubTab
import com.example.ui.components.HeroBannerImage
import com.example.ui.components.ProgressRing
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMetricCard
import com.example.ui.components.StatusBadge
import com.example.ui.theme.BabylonGold
import com.example.ui.theme.EmeraldVerified

@Composable
fun HomeScreen(
    profile: UserProfileEntity,
    progressList: List<LessonProgressEntity>,
    projectsCount: Int,
    lastCourseId: String,
    isDarkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    onOpenCourse: (String) -> Unit,
    onOpenTrack: (String) -> Unit,
    onOpenStudio: (StudioSubTab) -> Unit,
    onOpenHub: (HubSection) -> Unit,
    onOpenTab: (AppTab) -> Unit,
) {
    val totalLessons = remember { allLanguageCourses.sumOf { it.lessons.size } }
    val completedLessons = remember(progressList) { progressList.count { it.completed } }
    val lastCourse = remember(lastCourseId) {
        allLanguageCourses.find { it.id == lastCourseId } ?: allLanguageCourses.first()
    }
    val lastCourseDone = remember(progressList, lastCourse) {
        progressList.count { it.courseId == lastCourse.id && it.completed }
    }
    val lastCoursePct = if (lastCourse.lessons.isNotEmpty()) {
        lastCourseDone.toFloat() / lastCourse.lessons.size
    } else 0f
    val level = (profile.totalXp / 250) + 1

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        // Minimal clean top header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "هلا بيك، ${profile.displayName}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = "المستوى $level • ${profile.roleLabel}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(
                    onClick = { onToggleTheme(!isDarkTheme) },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceContainer)
                        .testTag("theme_toggle_button"),
                ) {
                    Icon(
                        imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = if (isDarkTheme) "التبديل إلى الوضع الفاتح" else "التبديل إلى الوضع الداكن",
                        tint = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }

        // Hero Banner
        item {
            HeroBannerImage(
                resId = R.drawable.img_hero_universe_1798729069120,
                contentDescription = "Iraqi Code Universe Hero",
                height = 196.dp,
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    StatusBadge(
                        text = "IRAQI CODE UNIVERSE • أوفلاين بالكامل",
                        tint = Color(0xFF22D3EE),
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "من الصفر إلى عالم\nصناعة التكنولوجيا",
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                            color = Color.White,
                        )
                        Text(
                            text = "25 لغة برمجة • 10 مسارات هندسية • مختبر ويب و SQLite حقيقي",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
        }

        // 4 Clean Metric Cards
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatMetricCard(Icons.Rounded.Bolt, "${profile.totalXp}", "نقاط XP", BabylonGold, Modifier.weight(1f))
                StatMetricCard(Icons.Rounded.LocalFireDepartment, "${profile.streakDays}", "أيام متتالية", Color(0xFFF43F5E), Modifier.weight(1f))
                StatMetricCard(Icons.Rounded.School, "$completedLessons/$totalLessons", "دروس منجزة", MaterialTheme.colorScheme.primary, Modifier.weight(1f))
                StatMetricCard(Icons.Rounded.FolderCopy, "$projectsCount", "مشاريعك", EmeraldVerified, Modifier.weight(1f))
            }
        }

        // Continue Learning Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onOpenCourse(lastCourse.id) }
                    .testTag("continue_learning_card"),
                color = MaterialTheme.colorScheme.surfaceContainer,
                tonalElevation = 2.dp,
            ) {
                Row(
                    modifier = Modifier
                        .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), RoundedCornerShape(22.dp))
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    ProgressRing(
                        progress = lastCoursePct,
                        centerLabel = "${(lastCoursePct * 100).toInt()}%",
                        progressColor = Color(lastCourse.accentHex),
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "كمّل رحلتك",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Text(
                            text = "${lastCourse.name} — ${lastCourse.arabicName}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = lastCourse.lessons.firstOrNull()?.title ?: "",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = "متابعة الدورة",
                        tint = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }

        // Quick Launch Labs & Tools Grid
        item {
            SectionHeader(title = "مختبراتك وأدواتك السريعة")
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickActionTile(
                        title = "مختبر SQLite الحقيقي",
                        subtitle = "نفّذ استعلامات فعلية",
                        icon = Icons.Rounded.Storage,
                        accent = Color(0xFF22D3EE),
                        tag = "quick_sql_lab",
                        modifier = Modifier.weight(1f),
                    ) { onOpenStudio(StudioSubTab.SQL) }
                    QuickActionTile(
                        title = "مختبر الويب الحي",
                        subtitle = "معاينة HTML/CSS/JS",
                        icon = Icons.Rounded.Language,
                        accent = BabylonGold,
                        tag = "quick_web_lab",
                        modifier = Modifier.weight(1f),
                    ) { onOpenStudio(StudioSubTab.WEB) }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickActionTile(
                        title = "التحديات والمسابقات",
                        subtitle = "اربح XP وشارات",
                        icon = Icons.Rounded.EmojiEvents,
                        accent = Color(0xFFF43F5E),
                        tag = "quick_challenges",
                        modifier = Modifier.weight(1f),
                    ) { onOpenHub(HubSection.CHALLENGES) }
                    QuickActionTile(
                        title = "القاموس العراقي",
                        subtitle = "شرح وصوت ناطق",
                        icon = Icons.Rounded.MenuBook,
                        accent = EmeraldVerified,
                        tag = "quick_glossary",
                        modifier = Modifier.weight(1f),
                    ) { onOpenHub(HubSection.GLOSSARY) }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickActionTile(
                        title = "مولد المشاريع",
                        subtitle = "فكرة + هيكل + كود",
                        icon = Icons.Rounded.RocketLaunch,
                        accent = Color(0xFFA78BFA),
                        tag = "quick_generator",
                        modifier = Modifier.weight(1f),
                    ) { onOpenHub(HubSection.GENERATOR) }
                    QuickActionTile(
                        title = "الذكاء التعليمي",
                        subtitle = "تحليل مستواك وتقدمك",
                        icon = Icons.Rounded.Insights,
                        accent = Color(0xFF38BDF8),
                        tag = "quick_analytics",
                        modifier = Modifier.weight(1f),
                    ) { onOpenHub(HubSection.ANALYTICS) }
                }
            }
        }

        // Featured Languages Horizontal Strip
        item {
            SectionHeader(
                title = "أكاديمية اللغات (25 لغة)",
                actionLabel = "عرض الكل",
                onAction = { onOpenTab(AppTab.ACADEMY) },
            )
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(allLanguageCourses.take(10), key = { it.id }) { course ->
                    val accent = Color(course.accentHex)
                    Surface(
                        modifier = Modifier
                            .width(142.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenCourse(course.id) },
                        color = MaterialTheme.colorScheme.surfaceContainer,
                    ) {
                        Column(
                            modifier = Modifier
                                .border(1.dp, accent.copy(alpha = 0.28f), RoundedCornerShape(18.dp))
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(accent.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = course.badge,
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.ExtraBold),
                                    color = accent,
                                )
                            }
                            Text(
                                text = course.name,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                            )
                            Text(
                                text = "${course.totalHours} ساعة • ${course.category}",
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

        // Featured Engineering Tracks
        item {
            SectionHeader(
                title = "المسارات الهندسية التخصصية",
                actionLabel = "الأكاديمية",
                onAction = { onOpenTab(AppTab.ACADEMY) },
            )
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                engineeringTracks.take(4).forEach { track ->
                    val accent = Color(track.accentHex)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenTrack(track.id) },
                        color = MaterialTheme.colorScheme.surfaceContainer,
                    ) {
                        Row(
                            modifier = Modifier
                                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f), RoundedCornerShape(18.dp))
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(accent.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(Icons.Rounded.Code, contentDescription = null, tint = accent)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(track.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                                Text(
                                    text = track.englishSubtitle,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent,
                                )
                            }
                            StatusBadge(text = track.categoryTag, tint = accent)
                        }
                    }
                }
            }
        }

        // Subtle AI Banner CTA
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { onOpenTab(AppTab.AI) },
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("مركز الذكاء الاصطناعي (12 مساعداً)", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        Text(
                            "معاينة تجريبية جاهزة — يتطلب تفعيل Firebase للربط الحي بـ Gemini.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 1.dp,
    ) {
        Column(
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.size(20.dp))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
