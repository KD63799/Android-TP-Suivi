package com.example.android_tp_suivi.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Teal80,
    primaryContainer = TealContainer80,
    secondary = Slate80,
    tertiary = Amber80,
    background = SurfaceDark,
    surface = SurfaceDark,
    surfaceVariant = VariantDark
)

private val LightColorScheme = lightColorScheme(
    primary = Teal40,
    primaryContainer = TealContainer40,
    secondary = Slate40,
    tertiary = Amber40,
    background = SurfaceLight,
    surface = SurfaceLight,
    surfaceVariant = VariantLight
)

@Composable
fun AndroidTPSuiviTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
