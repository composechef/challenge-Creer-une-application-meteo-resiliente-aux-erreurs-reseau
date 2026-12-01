package com.composechef.alize.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Sky,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCE7FF),
    onPrimaryContainer = Color(0xFF0B2A66),
    background = Mist,
    onBackground = Ink,
    surface = Mist,
    onSurface = Ink,
    onSurfaceVariant = Slate,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFAFBFD),
    surfaceContainer = Color.White,
    surfaceContainerHigh = Color(0xFFEEF2F8),
    surfaceContainerHighest = Color(0xFFE6EBF3),
    outlineVariant = Color(0xFFE1E6EE),
    error = Color(0xFFC62828),
)

private val DarkColors = darkColorScheme(
    primary = SkyLight,
    onPrimary = Color(0xFF0B2A66),
    primaryContainer = Color(0xFF1E3A78),
    onPrimaryContainer = Color(0xFFDCE7FF),
    background = Night,
    onBackground = Color(0xFFE6EAF2),
    surface = Night,
    onSurface = Color(0xFFE6EAF2),
    onSurfaceVariant = Color(0xFFA3ACBD),
    surfaceContainerLowest = Color(0xFF0A0F18),
    surfaceContainerLow = Color(0xFF131A28),
    surfaceContainer = Color(0xFF172033),
    surfaceContainerHigh = Color(0xFF1E283D),
    surfaceContainerHighest = Color(0xFF263149),
    outlineVariant = Color(0xFF2A3447),
    error = Color(0xFFFF8A80),
)

@Composable
fun AlizeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
