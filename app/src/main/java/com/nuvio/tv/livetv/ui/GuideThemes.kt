package com.nuvio.tv.livetv.ui

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme
import com.nuvio.tv.ui.theme.LocalNuvioColors
import com.nuvio.tv.ui.theme.LocalNuvioExtendedColors
import com.nuvio.tv.ui.theme.LocalNuvioFocusRingStyle
import com.nuvio.tv.ui.theme.LocalThemePalette
import com.nuvio.tv.ui.theme.NuvioColorScheme
import com.nuvio.tv.ui.theme.NuvioExtendedColors
import com.nuvio.tv.ui.theme.ThemeColorPalette
import com.nuvio.tv.ui.theme.createFocusRingStyle

/**
 * Live TV guide themes added 20 Dec 2026.
 * Celestial Q and TV Friend recolour Nuvio's own guide (page, tiles, focus).
 * The look follows imd-tv (GPL-3.0); those screens are not copied, because they
 * use a different player and channel model.
 */
internal val LocalGuideThemeId = staticCompositionLocalOf { "nuvio" }

internal fun normalizeGuideTheme(raw: String?): String = when (raw) {
    "q", "celestial_q" -> "q"
    "friend", "tv_friend" -> "friend"
    else -> "nuvio"
}

internal fun nextGuideTheme(raw: String): String = when (normalizeGuideTheme(raw)) {
    "nuvio" -> "q"
    "q" -> "friend"
    else -> "nuvio"
}

private val CelestialQ = ThemeColorPalette(
    secondary = Color(0xFFEEF3FF),
    secondaryVariant = Color(0xFF7FC4FF),
    onSecondary = Color(0xFF0A2C7E),
    onSecondaryVariant = Color(0xFF0A2C7E),
    focusRing = Color(0xFFFFFFFF),
    focusRingGradient = listOf(Color(0xFFFFFFFF), Color(0xFFD9E4F7)),
    focusBackground = Color(0xFFEEF3FF),
    background = Color(0xFF1A63D6),
    backgroundElevated = Color(0xFF0C3FA8),
    backgroundCard = Color(0xFF0B3A9C),
    surface = Color(0xFF1A63D6),
    surfaceVariant = Color(0xFF3B7FE6),
    panel = Color(0xFF0B3A9C),
    field = Color(0xFF0C3FA8),
    menu = Color(0xFF0B3A9C),
    modal = Color(0xFF0A2C7E),
    overlay = Color(0xCC0A2C7E),
    playerOverlay = Color(0xCC0A2C7E)
)

private val TvFriend = ThemeColorPalette(
    secondary = Color(0xFFEEF3FF),
    secondaryVariant = Color(0xFF8FA2FF),
    onSecondary = Color(0xFF0A1753),
    onSecondaryVariant = Color(0xFF0A1753),
    focusRing = Color(0xFFFFFFFF),
    focusRingGradient = listOf(Color(0xFFFFFFFF), Color(0xFFD5DEF6)),
    focusBackground = Color(0xFFEEF3FF),
    background = Color(0xFF102475),
    backgroundElevated = Color(0xFF132A81),
    backgroundCard = Color(0xFF2D459A),
    surface = Color(0xFF2D459A),
    surfaceVariant = Color(0xFF3A52A8),
    panel = Color(0xFF102475),
    field = Color(0xFF132A81),
    menu = Color(0xFF102475),
    modal = Color(0xFF0C1D60),
    overlay = Color(0xCC0C1D60),
    playerOverlay = Color(0xE60C1D60)
)

@Composable
internal fun GuideTheme(themeId: String, content: @Composable () -> Unit) {
    val id = normalizeGuideTheme(themeId)
    if (id == "nuvio") {
        CompositionLocalProvider(LocalGuideThemeId provides "nuvio", content = content)
        return
    }
    val palette = if (id == "q") CelestialQ else TvFriend
    val scheme = NuvioColorScheme(palette)
    val extended = NuvioExtendedColors(
        backgroundElevated = scheme.BackgroundElevated,
        backgroundCard = scheme.BackgroundCard,
        textSecondary = if (id == "friend") Color(0xFFB4B9D9) else Color(0xCCFFFFFF),
        textTertiary = if (id == "friend") Color(0xFF8FA2FF) else Color(0xB3FFFFFF),
        focusRing = scheme.FocusRing,
        focusBackground = scheme.FocusBackground,
        rating = scheme.Rating
    )
    val material = darkColorScheme(
        primary = scheme.Primary,
        onPrimary = scheme.OnPrimary,
        secondary = scheme.Secondary,
        onSecondary = scheme.OnSecondary,
        background = scheme.Background,
        surface = scheme.Surface,
        surfaceVariant = scheme.SurfaceVariant,
        onBackground = scheme.TextPrimary,
        onSurface = scheme.TextPrimary,
        onSurfaceVariant = extended.textSecondary
    )
    CompositionLocalProvider(
        LocalGuideThemeId provides id,
        LocalNuvioColors provides scheme,
        LocalNuvioExtendedColors provides extended,
        LocalThemePalette provides palette,
        LocalNuvioFocusRingStyle provides createFocusRingStyle(palette)
    ) {
        MaterialTheme(colorScheme = material, content = content)
    }
}

/** Bright page for Celestial Q and TV Friend. Nuvio's own backdrop is left alone. */
@Composable
internal fun Modifier.guideThemePage(themeId: String, nuvioBackdrop: String): Modifier {
    val id = normalizeGuideTheme(themeId)
    if (id == "nuvio") return this.guideBackdrop(nuvioBackdrop)
    val brush = if (id == "q") {
        Brush.linearGradient(listOf(Color(0xFF1A63D6), Color(0xFF0C3FA8)))
    } else {
        Brush.verticalGradient(listOf(Color(0xFF102475), Color(0xFF132A81)))
    }
    return this.background(brush)
}
