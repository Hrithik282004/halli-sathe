package com.example.halli_santhe.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val PremiumOrange = Color(0xFFFF9800)
val PremiumOrangeLight = Color(0xFFFFB74D)
val PremiumOrangeDark = Color(0xFFE65100)

val PriceGreen = Color(0xFF4CAF50)
val RatingYellow = Color(0xFFFFD700)

val DarkBgStart = Color(0xFF121212)
val DarkBgEnd = Color(0xFF000000)
val CardDark = Color(0xFF1E1E1E)
val GlassWhite = Color(0x1AFFFFFF)

val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFB0B0B0)

val PremiumGradient = Brush.verticalGradient(
    colors = listOf(PremiumOrange, PremiumOrangeDark)
)

val BackgroundGradient = Brush.verticalGradient(
    colors = listOf(DarkBgStart, DarkBgEnd)
)

val GlassGradient = Brush.verticalGradient(
    colors = listOf(Color.White.copy(alpha = 0.1f), Color.White.copy(alpha = 0.05f))
)