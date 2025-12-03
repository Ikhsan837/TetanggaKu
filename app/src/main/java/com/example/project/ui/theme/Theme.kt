package com.example.project.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    background = SurfaceColor,
    surface = SurfaceColor,
    primary = PrimaryText
)

@Composable
fun TetanggaKuTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = TetanggaKuTypography,
        content = content
    )
}
