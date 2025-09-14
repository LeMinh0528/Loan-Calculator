package com.example.loanvip.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val darkColorPalette = darkColorScheme(
    primary = ColorsApp.PrimaryColor,
    primaryContainer = ColorsApp.PrimaryVariantColor,
    secondary = ColorsApp.AccentColor,
)

private val lightColorPalette = lightColorScheme(
    primary = ColorsApp.PrimaryColor,
    primaryContainer = ColorsApp.PrimaryVariantColor,
    secondary = ColorsApp.AccentColor,
    background = ColorsApp.White,
    surfaceVariant = ColorsApp.White,
    surface = ColorsApp.LightSurface,

    /* Other default colors to override
    background = Color.White,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = Color.Black,
    onSurface = Color.Black,
    */
)

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        darkColorPalette
    } else {
        lightColorPalette
    }

    MaterialTheme(
        colorScheme = colors,
        typography = latoTypography(),
        shapes = Shapes,
        content = content
    )
}