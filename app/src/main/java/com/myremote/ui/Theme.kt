package com.myremote.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF6C8CFF),
    onPrimary = Color(0xFF05122E),
    primaryContainer = Color(0xFF1C2E5A),
    onPrimaryContainer = Color(0xFFD9E2FF),
    secondary = Color(0xFF8BD3C7),
    background = Color(0xFF0C0F14),
    onBackground = Color(0xFFE6E9F0),
    surface = Color(0xFF141922),
    onSurface = Color(0xFFE6E9F0),
    surfaceVariant = Color(0xFF1C222D),
    onSurfaceVariant = Color(0xFF9AA4B2),
    outline = Color(0xFF2A313D),
    outlineVariant = Color(0xFF222935),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF3B5BDB),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCE3FF),
    onPrimaryContainer = Color(0xFF0A1F5C),
    secondary = Color(0xFF177B6E),
    background = Color(0xFFF5F7FB),
    onBackground = Color(0xFF151821),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF151821),
    surfaceVariant = Color(0xFFEDF0F6),
    onSurfaceVariant = Color(0xFF5A6472),
    outline = Color(0xFFCBD2DE),
    outlineVariant = Color(0xFFE2E7EF),
)

enum class ThemeMode { SYSTEM, LIGHT, DARK }

@Composable
fun MyRemoteTheme(mode: ThemeMode, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val base = if (dark) DarkColors else LightColors
    // Apply the chosen accent colour.
    var scheme = base.copy(primary = AppSettings.accent)
    // Pure-black AMOLED look (dark mode only).
    if (dark && AppSettings.amoled) {
        scheme = scheme.copy(
            background = Color(0xFF000000),
            surface = Color(0xFF000000),
            surfaceVariant = Color(0xFF121212),
        )
    }
    MaterialTheme(colorScheme = scheme, content = content)
}
