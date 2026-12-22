package com.halmeoni.transit.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val SeniorColorScheme = lightColorScheme(
    primary = OdysseyColors.BrandPrimary,
    onPrimary = OdysseyColors.TextOnDark,
    primaryContainer = OdysseyColors.BrandPrimaryContainer,
    onPrimaryContainer = OdysseyColors.BrandPrimaryDark,
    secondary = OdysseyColors.BrandPrimaryDark,
    onSecondary = OdysseyColors.TextOnDark,
    background = OdysseyColors.Canvas,
    onBackground = OdysseyColors.TextPrimary,
    surface = OdysseyColors.Surface,
    onSurface = OdysseyColors.TextPrimary,
    surfaceVariant = OdysseyColors.SurfaceSubtle,
    onSurfaceVariant = OdysseyColors.TextSecondary,
    outline = OdysseyColors.BorderStrong,
    outlineVariant = OdysseyColors.BorderSubtle,
    error = OdysseyColors.DangerRed,
    onError = OdysseyColors.TextOnDark,
    errorContainer = OdysseyColors.DangerRedContainer,
    onErrorContainer = OdysseyColors.DangerRed
)

@Composable
fun HalmeoniTransitTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SeniorColorScheme,
        typography = Typography,
        content = content
    )
}
