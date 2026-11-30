package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.model.ThemeModePreference

@Immutable
data class StudioExtendedColors(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val surfaceHighest: Color,
    val border: Color,
    val borderStrong: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val accentContainer: Color,
    val accentLabel: Color,
    val codeSurface: Color
)

val DarkStudioColors = StudioExtendedColors(
    isDark = true,
    bg = ObsidianBg,
    surface = ObsidianSurface,
    surfaceElevated = ObsidianSurfaceElevated,
    surfaceHighest = ObsidianSurfaceHighest,
    border = BorderSlate,
    borderStrong = BorderSlateStrong,
    textPrimary = TextPrimary,
    textSecondary = TextSecondary,
    textMuted = TextMuted,
    accentContainer = ForgeOrangeContainer,
    accentLabel = ForgeAmber,
    codeSurface = Color(0xFF0A0B0F)
)

val LightStudioColors = StudioExtendedColors(
    isDark = false,
    bg = DaylightBg,
    surface = DaylightSurface,
    surfaceElevated = DaylightSurfaceElevated,
    surfaceHighest = DaylightSurfaceHighest,
    border = DaylightBorder,
    borderStrong = DaylightBorderStrong,
    textPrimary = DaylightTextPrimary,
    textSecondary = DaylightTextSecondary,
    textMuted = DaylightTextMuted,
    accentContainer = ForgeOrangeLightContainer,
    accentLabel = ForgeAmberDeep,
    codeSurface = Color(0xFFF8F9FC)
)

val LocalStudioColors = staticCompositionLocalOf { DarkStudioColors }

object StudioTheme {
    val colors: StudioExtendedColors
        @Composable
        get() = LocalStudioColors.current
}

private val ForgeDarkColorScheme = darkColorScheme(
    primary = ForgeOrange,
    onPrimary = ForgeOnOrange,
    primaryContainer = ForgeOrangeContainer,
    onPrimaryContainer = TextPrimary,
    secondary = DesignerViolet,
    onSecondary = ObsidianBg,
    secondaryContainer = ObsidianSurfaceHighest,
    onSecondaryContainer = TextPrimary,
    tertiary = QaEmerald,
    onTertiary = ObsidianBg,
    tertiaryContainer = ObsidianSurfaceElevated,
    onTertiaryContainer = QaEmerald,
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = ObsidianSurface,
    onSurface = TextPrimary,
    surfaceVariant = ObsidianSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = ObsidianSurface,
    surfaceContainer = ObsidianSurfaceElevated,
    surfaceContainerHigh = ObsidianSurfaceHighest,
    outline = BorderSlate,
    outlineVariant = BorderSlateStrong,
    error = ErrorCoral,
    onError = ObsidianBg
)

private val ForgeLightColorScheme = lightColorScheme(
    primary = ForgeOrange,
    onPrimary = Color.White,
    primaryContainer = ForgeOrangeLightContainer,
    onPrimaryContainer = ForgeAmberDeep,
    secondary = DesignerViolet,
    onSecondary = Color.White,
    secondaryContainer = DaylightSurfaceHighest,
    onSecondaryContainer = DaylightTextPrimary,
    tertiary = QaEmerald,
    onTertiary = Color.White,
    tertiaryContainer = DaylightSurfaceElevated,
    onTertiaryContainer = DaylightTextPrimary,
    background = DaylightBg,
    onBackground = DaylightTextPrimary,
    surface = DaylightSurface,
    onSurface = DaylightTextPrimary,
    surfaceVariant = DaylightSurfaceElevated,
    onSurfaceVariant = DaylightTextSecondary,
    surfaceContainerLowest = DaylightSurface,
    surfaceContainerLow = DaylightBg,
    surfaceContainer = DaylightSurfaceElevated,
    surfaceContainerHigh = DaylightSurfaceHighest,
    outline = DaylightBorder,
    outlineVariant = DaylightBorderStrong,
    error = Color(0xFFDC2626),
    onError = Color.White
)

private val ForgeShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ForgeStudioTheme(
    themeMode: ThemeModePreference = ThemeModePreference.DARK,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeModePreference.DARK -> true
        ThemeModePreference.LIGHT -> false
        ThemeModePreference.AUTO -> isSystemInDarkTheme()
    }
    val extendedColors = if (isDark) DarkStudioColors else LightStudioColors
    val colorScheme = if (isDark) ForgeDarkColorScheme else ForgeLightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.decorView.setBackgroundColor(extendedColors.bg.toArgb())
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !isDark
                controller.isAppearanceLightNavigationBars = !isDark
            }
        }
    }

    CompositionLocalProvider(LocalStudioColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ForgeTypography,
            shapes = ForgeShapes,
            content = content
        )
    }
}
