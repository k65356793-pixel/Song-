package com.sonora.player.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Colors = darkColorScheme(
    primary = Color(0xFF9D5CFF),
    onPrimary = Color.White,
    secondaryContainer = Color(0xFF34215A),
    onSecondaryContainer = Color(0xFFE5D6FF),
    background = Color.Black,
    onBackground = Color(0xFFF3EFFA),
    surface = Color.Black,
    onSurface = Color(0xFFF3EFFA),
    onSurfaceVariant = Color(0xFFABA4B8),
    surfaceContainer = Color(0xFF15131A)
)

@Composable
fun SonoraTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Colors, content = content)
}
