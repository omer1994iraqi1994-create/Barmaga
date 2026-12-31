package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.theme.CodeBg
import com.example.ui.theme.CodeComment
import com.example.ui.theme.CodeHeaderBg
import com.example.ui.theme.CodeKeyword
import com.example.ui.theme.CodeLineNumber
import com.example.ui.theme.CodeNumber
import com.example.ui.theme.CodePlain
import com.example.ui.theme.CodeString
import com.example.ui.theme.CodeTextStyle
import com.example.ui.theme.CodeType

private val KEYWORDS_REGEX = Regex(
    """\b(fun|val|var|class|data|interface|object|when|if|else|elif|for|while|in|return|def|import|from|package|public|private|protected|final|static|void|int|float|double|bool|boolean|String|let|const|function|async|await|try|catch|SELECT|FROM|WHERE|JOIN|ON|INNER|LEFT|ORDER|BY|DESC|ASC|GROUP|HAVING|INSERT|INTO|VALUES|UPDATE|SET|DELETE|CREATE|TABLE|PRIMARY|KEY|FOREIGN|REFERENCES|NOT|NULL|DEFAULT|AUTOINCREMENT|CHECK|EXISTS|DISTINCT|LIMIT|AS|AND|OR|struct|fn|echo|local|end|do|then|pragma|contract|external)\b"""
)
private val STRING_REGEX = Regex("""("[^"\\]*(?:\\.[^"\\]*)*"|'[^'\\]*(?:\\.[^'\\]*)*')""")
private val NUMBER_REGEX = Regex("""\b\d+(?:\.\d+)?\b""")
private val TYPE_REGEX = Regex("""\b[A-Z][A-Za-z0-9_]+\b""")

fun highlightSyntax(code: String): AnnotatedString = buildAnnotatedString {
    val lines = code.lines()
    lines.forEachIndexed { lineIdx, line ->
        val trimmed = line.trimStart()
        val isComment = trimmed.startsWith("//") || trimmed.startsWith("#") ||
            trimmed.startsWith("--") || trimmed.startsWith(";") || trimmed.startsWith("<!--")
        val startOffset = length
        append(line)
        if (isComment) {
            addStyle(SpanStyle(color = CodeComment), startOffset, startOffset + line.length)
        } else {
            addStyle(SpanStyle(color = CodePlain), startOffset, startOffset + line.length)
            TYPE_REGEX.findAll(line).forEach {
                addStyle(SpanStyle(color = CodeType), startOffset + it.range.first, startOffset + it.range.last + 1)
            }
            KEYWORDS_REGEX.findAll(line).forEach {
                addStyle(SpanStyle(color = CodeKeyword, fontWeight = FontWeight.SemiBold), startOffset + it.range.first, startOffset + it.range.last + 1)
            }
            NUMBER_REGEX.findAll(line).forEach {
                addStyle(SpanStyle(color = CodeNumber), startOffset + it.range.first, startOffset + it.range.last + 1)
            }
            STRING_REGEX.findAll(line).forEach {
                addStyle(SpanStyle(color = CodeString), startOffset + it.range.first, startOffset + it.range.last + 1)
            }
        }
        if (lineIdx < lines.lastIndex) append('\n')
    }
}

@Composable
fun SyntaxCodeBlock(
    code: String,
    language: String,
    modifier: Modifier = Modifier,
    fontSizeSp: Int = 13,
) {
    val context = LocalContext.current
    val highlighted = remember(code) { highlightSyntax(code) }
    val lineCount = remember(code) { code.lines().size }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CodeBg)
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f), RoundedCornerShape(16.dp)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CodeHeaderBg)
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(Modifier.size(9.dp).clip(RoundedCornerShape(9.dp)).background(Color(0xFFF43F5E)))
                Box(Modifier.size(9.dp).clip(RoundedCornerShape(9.dp)).background(Color(0xFFF59E0B)))
                Box(Modifier.size(9.dp).clip(RoundedCornerShape(9.dp)).background(Color(0xFF10B981)))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = language.uppercase(),
                    style = CodeTextStyle.copy(fontSize = 11.sp, fontWeight = FontWeight.Bold),
                    color = Color(0xFF38BDF8),
                )
            }
            IconButton(
                onClick = {
                    val cb = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cb.setPrimaryClip(ClipData.newPlainText("code", code))
                    Toast.makeText(context, "تم نسخ الكود", Toast.LENGTH_SHORT).show()
                },
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = "نسخ الكود",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(18.dp),
                )
            }
        }
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(12.dp),
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    for (i in 1..lineCount) {
                        Text(
                            text = i.toString(),
                            style = CodeTextStyle.copy(fontSize = fontSizeSp.sp, lineHeight = (fontSizeSp + 7).sp),
                            color = CodeLineNumber,
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    text = highlighted,
                    style = CodeTextStyle.copy(fontSize = fontSizeSp.sp, lineHeight = (fontSizeSp + 7).sp),
                )
            }
        }
    }
}

@Composable
fun HeroBannerImage(
    @DrawableRes resId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier,
    height: Dp = 190.dp,
    content: @Composable () -> Unit,
) {
    val previewPainter = if (LocalInspectionMode.current) painterResource(resId) else null
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f), RoundedCornerShape(24.dp)),
    ) {
        AsyncImage(
            model = resId,
            contentDescription = contentDescription,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xD9070B14),
                            Color(0x99070B14),
                            Color(0x33070B14),
                        )
                    )
                )
        )
        content()
    }
}

@Composable
fun ProgressRing(
    progress: Float,
    size: Dp = 68.dp,
    strokeWidth: Dp = 7.dp,
    trackColor: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
    progressColor: Color = MaterialTheme.colorScheme.primary,
    centerLabel: String,
) {
    Box(modifier = Modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = strokeWidth.toPx()
            val diameter = this.size.minDimension - stroke
            val topLeft = Offset(stroke / 2f, stroke / 2f)
            val arcSize = Size(diameter, diameter)
            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
            drawArc(
                color = progressColor,
                startAngle = -90f,
                sweepAngle = (progress.coerceIn(0f, 1f)) * 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }
        Text(
            text = centerLabel,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
fun StatMetricCard(
    icon: ImageVector,
    value: String,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Icon(icon, contentDescription = label, tint = accent, modifier = Modifier.size(20.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onBackground,
        )
        if (actionLabel != null && onAction != null) {
            TextButton(onClick = onAction) {
                Text(actionLabel, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
fun StatusBadge(
    text: String,
    tint: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(99.dp),
        color = tint.copy(alpha = 0.14f),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = tint,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}
