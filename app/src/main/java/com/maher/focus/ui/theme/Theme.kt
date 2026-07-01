package com.maher.focus.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val FocusLightColorScheme = lightColorScheme(
    primary = Color(0xFF5F7F70),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCEBE4),
    onPrimaryContainer = Color(0xFF18382F),
    secondary = Color(0xFF7A7F65),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFEAEBD9),
    tertiary = Color(0xFF8A6F54),
    background = Color(0xFFF4F6F1),
    onBackground = Color(0xFF1D211D),
    surface = Color(0xFFFFFEFA),
    onSurface = Color(0xFF20231F),
    surfaceVariant = Color(0xFFE9EEE7),
    onSurfaceVariant = Color(0xFF566058),
    outline = Color(0xFFC9D1C7),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002)
)

@Composable
fun MaherFocusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FocusLightColorScheme,
        typography = Typography,
        content = content
    )
}
