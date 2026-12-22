package com.halmeoni.transit.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Odyssey Design System (ODS v1.0) Color Tokens.
 * Single source of truth for all surface, brand, semantic, and text colors.
 */
object OdysseyColors {
    // Neutrals & Surfaces
    val Canvas = Color(0xFFF4F6F9)
    val Surface = Color(0xFFFFFFFF)
    val SurfaceSubtle = Color(0xFFEDF2F7)
    val BorderSubtle = Color(0xFFDCE3EC)
    val BorderStrong = Color(0xFF94A3B8)

    // Brand
    val BrandPrimary = Color(0xFF0F4C81)
    val BrandPrimaryDark = Color(0xFF0A355C)
    val BrandPrimaryContainer = Color(0xFFE6F0FA)

    // Semantic — Home / Success / Realtime Available
    val HomeGreen = Color(0xFF166534)
    val HomeGreenContainer = Color(0xFFE8F5EC)
    val HomeGreenBorder = Color(0xFF86EFAC)
    val HomeGreenText = Color(0xFF14532D)

    // Semantic — Danger / Error / Unconfigured
    val DangerRed = Color(0xFFC62828)
    val DangerRedContainer = Color(0xFFFEECEC)

    // Semantic — Warning / Stale
    val WarningAmber = Color(0xFFB45309)
    val WarningAmberContainer = Color(0xFFFEF3C7)
    val WarningAmberBorder = Color(0xFFFCD34D)

    // Text
    val TextPrimary = Color(0xFF111827)
    val TextSecondary = Color(0xFF475569)
    val TextTertiary = Color(0xFF64748B)
    val TextOnDark = Color(0xFFFFFFFF)
}

/**
 * Contrast-tuned official Seoul/Gyeonggi transit line colors (WCAG >= 4.5:1 with white text).
 */
object OdysseyTransitColors {
    // Bus types (ODsay lane.type)
    val BusTrunk = Color(0xFF2563EB)    // 간선 (파랑)
    val BusBranch = Color(0xFF16A34A)   // 지선 (초록)
    val BusCircular = Color(0xFFB47B00) // 순환 (대비 보정 노랑)
    val BusExpress = Color(0xFFDC2626)  // 광역/직행 (빨강)
    val BusTown = Color(0xFF65A30D)     // 마을 (연두)

    // Subway lines (ODsay subwayCode)
    val Line1 = Color(0xFF0052A4)
    val Line2 = Color(0xFF00A84D)
    val Line3 = Color(0xFFD96A0B)
    val Line4 = Color(0xFF0082B3)
    val Line5 = Color(0xFF8A5CA0)
    val Line6 = Color(0xFFB5651D)
    val Line7 = Color(0xFF687300)
    val Line8 = Color(0xFFD4145A)
    val Line9 = Color(0xFF8D7E5C)
    val Arex = Color(0xFF007FB8)
    val Shinbundang = Color(0xFFC8102E)
    val GyeonguiJungang = Color(0xFF2E8B70)
    val SuinBundang = Color(0xFFD98200)
    val Sillim = Color(0xFF4B79B8)
}

// Backward-compatible aliases mapped to ODS v1.0 tokens
val PrimaryBlue = OdysseyColors.BrandPrimary
val OnPrimaryWhite = OdysseyColors.TextOnDark
val SecondaryDarkBlue = OdysseyColors.BrandPrimaryDark
val HomeButtonGreen = OdysseyColors.HomeGreen
val ActionRed = OdysseyColors.DangerRed
val BackgroundWhite = OdysseyColors.Canvas
val SurfaceLight = OdysseyColors.Surface
val TextBlack = OdysseyColors.TextPrimary
val BorderDark = OdysseyColors.BorderStrong
