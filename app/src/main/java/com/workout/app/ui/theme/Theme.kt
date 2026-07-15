package com.workout.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ── Brand colors ──────────────────────────────────────────────────
val Purple80    = Color(0xFFCBB2FF)
val Purple40    = Color(0xFF6B48FF)
val PurpleDark  = Color(0xFF4A27E0)

val Pink80      = Color(0xFFFFB3D1)
val Pink40      = Color(0xFFE0006E)

// ── Phase colors used in the Workout screen ───────────────────────
val SqueezePurple = Color(0xFF7C3AED)   // deep violet — contraction
val RelaxCyan     = Color(0xFF0891B2)   // teal-blue   — release
val RestGreen     = Color(0xFF059669)   // emerald     — rest
val PrepareAmber  = Color(0xFFD97706)   // amber       — prepare countdown

// ── Accent color ───────────────────────────────────────────────────
val WorkoutPurple   = Color(0xFF7C3AED)

private val LightColorScheme = lightColorScheme(
    primary          = Purple40,
    onPrimary        = Color.White,
    primaryContainer = Color(0xFFEDE9FE),
    onPrimaryContainer = PurpleDark,
    secondary        = Pink40,
    onSecondary      = Color.White,
    background       = Color(0xFFF8F6FF),
    surface          = Color.White,
    onBackground     = Color(0xFF1C1B1F),
    onSurface        = Color(0xFF1C1B1F),
    surfaceVariant   = Color(0xFFF3EEFF),
)

@Composable
fun WorkoutTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography(),
        content = content
    )
}
