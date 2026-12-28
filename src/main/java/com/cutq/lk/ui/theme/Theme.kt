package com.cutq.lk.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CutQDarkColorScheme = darkColorScheme(
    primary = CutQGold,
    onPrimary = CutQBlack,
    primaryContainer = CutQGoldDark,
    onPrimaryContainer = CutQGoldLight,

    secondary = CutQGoldLight,
    onSecondary = CutQBlack,

    background = CutQBlack,
    onBackground = CutQWhite,

    surface = CutQSurface,
    onSurface = CutQWhite,

    surfaceVariant = CutQSurfaceVariant,
    onSurfaceVariant = CutQGrey,

    error = CutQError,
    onError = CutQWhite,

    outline = CutQGoldDark
)

@Composable
fun CutQTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CutQDarkColorScheme,
        typography = Typography,
        content = content
    )
}