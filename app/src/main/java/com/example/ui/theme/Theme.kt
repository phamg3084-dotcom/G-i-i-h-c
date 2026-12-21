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
import androidx.compose.ui.unit.dp

@Immutable
data class SemanticColors(
    val safeFg: Color,
    val safeBg: Color,
    val midFg: Color,
    val midBg: Color,
    val reachFg: Color,
    val reachBg: Color,
    val aiFg: Color,
    val aiBg: Color,
    val ctaStart: Color,
    val ctaEnd: Color,
)

private val LightSemanticColors = SemanticColors(
    safeFg = SafeGreen,
    safeBg = SafeGreenBg,
    midFg = MidAmber,
    midBg = MidAmberBg,
    reachFg = ReachRed,
    reachBg = ReachRedBg,
    aiFg = AiViolet,
    aiBg = AiVioletContainer,
    ctaStart = SapphireBright,
    ctaEnd = AiViolet,
)

private val DarkSemanticColors = SemanticColors(
    safeFg = DarkSafeGreen,
    safeBg = DarkSafeGreenBg,
    midFg = DarkMidAmber,
    midBg = DarkMidAmberBg,
    reachFg = DarkReachRed,
    reachBg = DarkReachRedBg,
    aiFg = DarkTertiary,
    aiBg = DarkTertiaryContainer,
    ctaStart = SapphireBright,
    ctaEnd = AiViolet,
)

val LocalSemanticColors = staticCompositionLocalOf { LightSemanticColors }

private val LightColorScheme = lightColorScheme(
    primary = SapphireBright,
    onPrimary = Color.White,
    primaryContainer = SapphireContainer,
    onPrimaryContainer = OnSapphireContainer,
    secondary = AcademicGold,
    onSecondary = Color.White,
    secondaryContainer = AcademicGoldContainer,
    onSecondaryContainer = OnAcademicGoldContainer,
    tertiary = AiViolet,
    onTertiary = Color.White,
    tertiaryContainer = AiVioletContainer,
    onTertiaryContainer = OnAiVioletContainer,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    outlineVariant = LightSurfaceVariant,
    error = ReachRed,
    onError = Color.White,
    errorContainer = ReachRedBg,
    onErrorContainer = ReachRed,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = Color(0xFF2B1C00),
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = Color(0xFF221357),
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkSurfaceVariant,
    error = DarkReachRed,
    onError = Color(0xFF450A0A),
    errorContainer = DarkReachRedBg,
    onErrorContainer = DarkReachRed,
)

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun TraCuuDaiHocTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semantics = if (darkTheme) DarkSemanticColors else LightSemanticColors
    CompositionLocalProvider(LocalSemanticColors provides semantics) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content,
        )
    }
}
