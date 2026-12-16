package com.zero.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ZeroGold = Color(0xFFD6B85A)
private val ZeroBackground = Color(0xFF101114)
private val ZeroSurface = Color(0xFF1A1C21)
private val ZeroText = Color(0xFFF2F0E8)

private val ZeroColors = darkColorScheme(
    primary = ZeroGold,
    onPrimary = Color(0xFF17140A),
    secondary = Color(0xFFE8D28A),
    background = ZeroBackground,
    onBackground = ZeroText,
    surface = ZeroSurface,
    onSurface = ZeroText
)

@Composable
fun ZeroTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ZeroColors,
        content = content
    )
}
