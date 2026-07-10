package com.animeeditai.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Design tokens for Anime Edit AI.
 *
 * Palette rationale: the product's whole job is turning audio beats into
 * visual cuts and flashes, so the accent pair is a violet -> hot-magenta
 * gradient that reads as an "impact frame" / RGB-split flash rather than a
 * generic single accent color. Background stays near-black so preview
 * thumbnails and video content are the brightest thing on screen, the way
 * every real editing app (Premiere, CapCut, etc.) is lit.
 */

// Base surfaces
val Ink = Color(0xFF0A0A0F)          // background
val InkSurface = Color(0xFF15151D)   // cards, raised surfaces
val InkSurfaceAlt = Color(0xFF1D1D28) // secondary surface, input fields
val InkLine = Color(0xFF2A2A38)      // hairlines, dividers

// Signature accent pair — "impact flash"
val Violet = Color(0xFF7C4DFF)
val Magenta = Color(0xFFFF3D5F)
val Cyan = Color(0xFF00E5FF)

// Text
val TextPrimary = Color(0xFFF2F2F7)
val TextSecondary = Color(0xFFA3A3B2)
val TextMuted = Color(0xFF6B6B7A)

val ImpactGradient = Brush.horizontalGradient(listOf(Violet, Magenta))
val ImpactGradientVertical = Brush.verticalGradient(listOf(Violet, Magenta))

val AnimeEditDarkColorScheme = darkColorScheme(
    primary = Violet,
    secondary = Cyan,
    tertiary = Magenta,
    background = Ink,
    surface = InkSurface,
    surfaceVariant = InkSurfaceAlt,
    outline = InkLine,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary
)

// Shape scale — slightly more rounded than stock Material, editing-app feel
val AnimeEditShapes = androidx.compose.material3.Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

// Typography — a clear, wide scale; eyebrow/label styles use letter-spacing
// and uppercase to read as UI chrome rather than body prose.
val AnimeEditTypography = Typography(
    displayLarge = TextStyle(
        fontWeight = FontWeight.Black,
        fontSize = 34.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = TextSecondary
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        letterSpacing = 1.2.sp
    ),
    labelSmall = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        letterSpacing = 1.4.sp,
        color = TextMuted
    )
)
