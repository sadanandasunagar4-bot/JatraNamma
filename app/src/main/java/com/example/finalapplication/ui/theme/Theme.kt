package com.example.finalapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val SaffronOrange = Color(0xFFFF6F00)
val DeepRed = Color(0xFFB71C1C)
val GoldenYellow = Color(0xFFFFD600)
val CreamWhite = Color(0xFFFFF8E1)
val DarkBrown = Color(0xFF3E2723)

private val JatreLightColorScheme = lightColorScheme(
    primary = SaffronOrange,
    secondary = DeepRed,
    tertiary = GoldenYellow,
    background = CreamWhite,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = DarkBrown,
    onSurface = DarkBrown,
)

@Composable
fun JatraNammaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = JatreLightColorScheme,
        content = content
    )
}