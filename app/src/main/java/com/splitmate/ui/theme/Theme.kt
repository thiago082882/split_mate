package com.splitmate.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary              = Primary,
    onPrimary            = BgBase,
    primaryContainer     = PrimaryVariant,
    onPrimaryContainer   = Color.White,
    secondary            = PrimaryLight,
    onSecondary          = BgBase,
    background           = BgBase,
    onBackground         = TextHigh,
    surface              = BgSurface,
    onSurface            = TextHigh,
    surfaceVariant       = BgElevated,
    onSurfaceVariant     = TextMedium,
    outline              = CardStroke,
    error                = StatusError,
    onError              = Color.White
)

@Composable
fun SplitMateTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography  = SplitMateTypography,
        shapes      = SplitMateShapes,
        content     = content
    )
}
