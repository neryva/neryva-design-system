package com.example.neryva.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = ActionBlue,
    secondary = BrandCyan,
    tertiary = Success,
    background = Abyss,
    surface = Panel,
    surfaceVariant = ElevatedSurface,
    outline = SubtleBorder,
    onPrimary = Abyss,
    onSecondary = Abyss,
    onTertiary = Abyss,
    onBackground = PrimaryText,
    onSurface = PrimaryText,
    onSurfaceVariant = SecondaryText
)

private val LightColorScheme = lightColorScheme(
    primary = ActionBlue,
    secondary = BrandCyan,
    tertiary = Success,
    background = PrimaryText,
    surface = PrimaryText,
    surfaceVariant = ElevatedSurface,
    outline = SubtleBorder,
    onPrimary = Abyss,
    onSecondary = Abyss,
    onTertiary = Abyss,
    onBackground = Abyss,
    onSurface = Abyss,
    onSurfaceVariant = SecondaryText
)

@Composable
fun NeryvaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NeryvaTypography,
        content = content
    )
}
