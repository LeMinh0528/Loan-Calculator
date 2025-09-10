package com.example.loanvip.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val darkColorPalette = darkColorScheme(
    primary = Colors.PrimaryColor,
    primaryContainer = Colors.PrimaryVariantColor,
    secondary = Colors.AccentColor,
)

private val lightColorPalette = lightColorScheme(
    primary = Colors.PrimaryColor,
    primaryContainer = Colors.PrimaryVariantColor,
    secondary = Colors.AccentColor,
    background = Colors.White,
    surfaceVariant = Colors.White,
    surface = Colors.LightSurface,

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