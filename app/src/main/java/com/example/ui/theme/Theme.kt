package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = OnEmeraldPrimary,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = GoldSecondary,
    onSecondary = OnGoldSecondary,
    secondaryContainer = GoldContainer,
    onSecondaryContainer = OnGoldContainer,
    tertiary = TealTertiary,
    onTertiary = OnTealTertiary,
    tertiaryContainer = TealContainer,
    onTertiaryContainer = OnTealContainer,
    background = IvoryBackground,
    onBackground = InkOnIvory,
    surface = WhiteSurface,
    onSurface = InkOnIvory,
    surfaceVariant = IvorySurfaceVariant,
    onSurfaceVariant = MutedInkVariant,
    surfaceContainerLowest = WhiteSurface,
    surfaceContainerLow = Color(0xFFFDFCF9),
    surfaceContainer = Color(0xFFF6F4EC),
    surfaceContainerHigh = Color(0xFFEFECE3),
    surfaceContainerHighest = Color(0xFFE8E4D8),
    outline = SoftBorder,
    outlineVariant = SoftBorderLight,
    error = ErrorLight,
    onError = OnErrorLight
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldPrimaryDark,
    onPrimary = OnEmeraldPrimaryDark,
    primaryContainer = EmeraldContainerDark,
    onPrimaryContainer = OnEmeraldContainerDark,
    secondary = GoldSecondaryDark,
    onSecondary = OnGoldSecondaryDark,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = OnGoldContainerDark,
    tertiary = TealTertiaryDark,
    onTertiary = OnTealTertiaryDark,
    tertiaryContainer = TealContainerDark,
    onTertiaryContainer = OnTealContainerDark,
    background = ObsidianBackground,
    onBackground = LightOnObsidian,
    surface = ObsidianSurface,
    onSurface = LightOnObsidian,
    surfaceVariant = ObsidianSurfaceVariant,
    onSurfaceVariant = MutedLightVariant,
    surfaceContainerLowest = Color(0xFF0A120E),
    surfaceContainerLow = Color(0xFF111C17),
    surfaceContainer = Color(0xFF16241E),
    surfaceContainerHigh = Color(0xFF1C2E26),
    surfaceContainerHighest = Color(0xFF23382F),
    outline = DarkSoftBorder,
    outlineVariant = DarkSoftBorderSubtle,
    error = ErrorDark,
    onError = OnErrorDark
)

val KanzShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Immutable
data class KanzExtendedColors(
    val quranBadgeBg: Color,
    val quranBadgeFg: Color,
    val sunnahBadgeBg: Color,
    val sunnahBadgeFg: Color,
    val generalBadgeBg: Color,
    val generalBadgeFg: Color,
    val goldAccent: Color,
    val heroGradientStart: Color,
    val heroGradientEnd: Color,
    val subtleDivider: Color
)

private val LightExtendedColors = KanzExtendedColors(
    quranBadgeBg = Color(0xFFDDF1E7),
    quranBadgeFg = Color(0xFF0B5D3E),
    sunnahBadgeBg = Color(0xFFF6EBD2),
    sunnahBadgeFg = Color(0xFF8A651D),
    generalBadgeBg = Color(0xFFE0ECEF),
    generalBadgeFg = Color(0xFF2E545E),
    goldAccent = Color(0xFFB58E3E),
    heroGradientStart = Color(0xFF084B32),
    heroGradientEnd = Color(0xFF0E6E4A),
    subtleDivider = Color(0xFFE8E4D8)
)

private val DarkExtendedColors = KanzExtendedColors(
    quranBadgeBg = Color(0xFF164230),
    quranBadgeFg = Color(0xFF7AD6AE),
    sunnahBadgeBg = Color(0xFF3E3012),
    sunnahBadgeFg = Color(0xFFE8CB84),
    generalBadgeBg = Color(0xFF1C3A42),
    generalBadgeFg = Color(0xFF9BC6D0),
    goldAccent = Color(0xFFE0C075),
    heroGradientStart = Color(0xFF0F3B2A),
    heroGradientEnd = Color(0xFF16523A),
    subtleDivider = Color(0xFF23382F)
)

val LocalKanzColors = staticCompositionLocalOf { LightExtendedColors }

@Composable
fun KanzAlDuaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl,
        LocalKanzColors provides extendedColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = KanzTypography,
            shapes = KanzShapes,
            content = content
        )
    }
}
