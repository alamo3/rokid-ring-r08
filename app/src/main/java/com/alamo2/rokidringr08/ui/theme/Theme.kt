package com.alamo2.rokidringr08.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/**
 * Monochrome green theme for the Rokid glasses OLED display.
 * All surfaces are black, all interactive elements are green.
 */
private val GlassesColorScheme = darkColorScheme(
    primary       = TerminalGreen,
    onPrimary     = TerminalBlack,
    secondary     = TerminalDimGreen,
    onSecondary   = TerminalBlack,
    tertiary      = TerminalAmber,
    background    = TerminalBlack,
    onBackground  = TerminalGreen,
    surface       = TerminalBlack,
    onSurface     = TerminalGreen,
    surfaceVariant = TerminalDarkGreen,
    onSurfaceVariant = TerminalDimGreen,
    outline       = TerminalDimGreen,
)

@Composable
fun RokidRingR08Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GlassesColorScheme,
        typography = Typography,
        content = content
    )
}