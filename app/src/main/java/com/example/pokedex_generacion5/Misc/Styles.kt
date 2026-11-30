package com.example.pokedex_generacion5.Misc

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val UnovaBgDark = Color(0xFF0E1320)
val UnovaSurface = Color(0xFF182032)
val UnovaSurfaceElevated = Color(0xFF222D45)
val UnovaAccentRed = Color(0xFFE63946)
val UnovaAccentCyan = Color(0xFF38BDF8)
val UnovaTextPrimary = Color(0xFFF8FAFC)
val UnovaTextSecondary = Color(0xFF94A3B8)

private val UnovaColorScheme = darkColorScheme(
    primary = UnovaAccentRed,
    secondary = UnovaAccentCyan,
    background = UnovaBgDark,
    surface = UnovaSurface,
    surfaceVariant = UnovaSurfaceElevated,
    onPrimary = Color.White,
    onBackground = UnovaTextPrimary,
    onSurface = UnovaTextPrimary,
    onSurfaceVariant = UnovaTextSecondary
)

@Composable
fun PokedexUnovaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = UnovaColorScheme,
        content = content
    )
}

fun colorByType(type: String): Color = when (type.lowercase()) {
    "normal" -> Color(0xFFA8A77A)
    "fire" -> Color(0xFFEE8130)
    "water" -> Color(0xFF6390F0)
    "electric" -> Color(0xFFF7D02C)
    "grass" -> Color(0xFF7AC74C)
    "ice" -> Color(0xFF96D9D6)
    "fighting" -> Color(0xFFC22E28)
    "poison" -> Color(0xFFA33EA1)
    "ground" -> Color(0xFFE2BF65)
    "flying" -> Color(0xFFA98FF3)
    "psychic" -> Color(0xFFF95587)
    "bug" -> Color(0xFFA6B91A)
    "rock" -> Color(0xFFB6A136)
    "ghost" -> Color(0xFF735797)
    "dragon" -> Color(0xFF6F35FC)
    "dark" -> Color(0xFF705746)
    "steel" -> Color(0xFFB7B7CE)
    "fairy" -> Color(0xFFD685AD)
    else -> Color(0xFF64748B)
}