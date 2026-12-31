package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = TigrisCyan,
    onPrimary = Color(0xFF042029),
    primaryContainer = TigrisCyanContainer,
    onPrimaryContainer = Color(0xFFA5F3FC),
    secondary = BabylonGold,
    onSecondary = Color(0xFF2B1A00),
    secondaryContainer = BabylonGoldContainer,
    onSecondaryContainer = Color(0xFFFDE68A),
    tertiary = EmeraldVerified,
    onTertiary = Color(0xFF032319),
    tertiaryContainer = EmeraldContainer,
    onTertiaryContainer = Color(0xFFA7F3D0),
    error = RoseError,
    onError = Color.White,
    errorContainer = RoseContainer,
    onErrorContainer = Color(0xFFFECDD3),
    background = ObsidianBg,
    onBackground = DarkOnBg,
    surface = MidnightSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = MidnightElevated,
    onSurfaceVariant = DarkMutedText,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = MidnightSurface,
    surfaceContainer = MidnightElevated,
    surfaceContainerHigh = MidnightCardHigh,
    surfaceContainerHighest = Color(0xFF243252),
    outline = MidnightBorder,
    outlineVariant = Color(0xFF1A243C),
)

private val LightColorScheme = lightColorScheme(
    primary = LightCyanPrimary,
    onPrimary = Color.White,
    primaryContainer = LightCyanContainer,
    onPrimaryContainer = Color(0xFF064E5C),
    secondary = LightGoldSecondary,
    onSecondary = Color.White,
    secondaryContainer = LightGoldContainer,
    onSecondaryContainer = Color(0xFF78350F),
    tertiary = LightEmerald,
    onTertiary = Color.White,
    tertiaryContainer = LightEmeraldContainer,
    onTertiaryContainer = Color(0xFF064E3B),
    error = LightError,
    onError = Color.White,
    errorContainer = LightErrorContainer,
    onErrorContainer = Color(0xFF881337),
    background = LightCanvas,
    onBackground = LightOnBg,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightElevated,
    onSurfaceVariant = LightMutedText,
    surfaceContainerLowest = LightSurface,
    surfaceContainerLow = Color(0xFFF8FAFE),
    surfaceContainer = LightElevated,
    surfaceContainerHigh = LightCardHigh,
    surfaceContainerHighest = Color(0xFFD6E1F2),
    outline = LightBorder,
    outlineVariant = Color(0xFFE2E8F0),
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun IraqiCodeUniverseTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content,
        )
    }
}
