package com.example.jetpack2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CoronaColorScheme = darkColorScheme(
    primary = Crimson,
    onPrimary = TextWhite,
    secondary = TextGray,
    onSecondary = TextWhite,
    background = DarkBackground,
    onBackground = TextWhite,
    surface = DarkCard,
    onSurface = TextWhite,
    surfaceVariant = DarkSurface,
    onSurfaceVariant = TextGray
)

@Composable
fun JetPack2Theme(
    darkTheme: Boolean = true, // приложение заточено под тёмную тему
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CoronaColorScheme,
        typography = Typography,
        content = content
    )
}
