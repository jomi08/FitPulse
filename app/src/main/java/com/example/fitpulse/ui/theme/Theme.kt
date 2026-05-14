package com.example.fitpulse.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── FitPulse Brand Colors ─────────────────────────────────────────────────────

val DeepPurple     = Color(0xFF1A0533)
val DarkPurple     = Color(0xFF2D1B69)
val MidPurple      = Color(0xFF4A2C8A)
val LightPurple    = Color(0xFF7C4DFF)
val Gold           = Color(0xFFFFD700)
val GoldLight      = Color(0xFFFFE57F)
val GoldDark       = Color(0xFFB8860B)
val NeonGreen      = Color(0xFF00E676)
val CardDark       = Color(0xFF1E0A3C)
val CardMid        = Color(0xFF2A1458)
val TextPrimary    = Color(0xFFFFFFFF)
val TextSecondary  = Color(0xFFB0A8C8)
val DividerColor   = Color(0xFF3D2572)

val FitPulseColorScheme = darkColorScheme(
    primary        = Gold,
    onPrimary      = DeepPurple,
    secondary      = LightPurple,
    onSecondary    = TextPrimary,
    background     = DeepPurple,
    onBackground   = TextPrimary,
    surface        = CardDark,
    onSurface      = TextPrimary,
    tertiary       = NeonGreen,
    outline        = DividerColor
)

@Composable
fun FitPulseTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FitPulseColorScheme,
        content = content
    )
}