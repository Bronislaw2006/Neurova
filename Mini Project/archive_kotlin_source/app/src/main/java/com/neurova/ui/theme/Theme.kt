package com.neurova.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = NeurovaNavy,
    onPrimary = Color.White,
    primaryContainer = NeurovaNavyLight,
    onPrimaryContainer = Color.White,
    secondary = NeurovaSage,
    onSecondary = Color.White,
    secondaryContainer = NeurovaSageLight,
    onSecondaryContainer = NeurovaNavy,
    tertiary = NeurovaTeal,
    background = NeurovaCream,
    onBackground = NeurovaTextPrimary,
    surface = NeurovaCream,
    onSurface = NeurovaTextPrimary,
    surfaceVariant = Color.White,
    onSurfaceVariant = NeurovaTextSecondary,
    outline = NeurovaBorder
)

@Composable
fun NeurovaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
