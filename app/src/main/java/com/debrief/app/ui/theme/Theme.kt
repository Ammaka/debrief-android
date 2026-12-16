package com.debrief.app.ui.theme


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color




private val LightColorScheme = lightColorScheme(

    primary = Navy,
    onPrimary = Color.White,

    secondary = Mint,
    onSecondary = Navy,

    primaryContainer = Mint,
    onPrimaryContainer = Navy,

    background = LightBackground,
    onBackground = LightTextPrimary,

    surface = LightSurface,
    onSurface = LightTextPrimary,

    surfaceVariant = Color(0xFFE4EBEF),
    onSurfaceVariant = LightTextSecondary,

    error = Error,
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(

    primary = DarkPrimary,
    onPrimary = Navy,

    secondary = Mint,
    onSecondary = Navy,

    primaryContainer = Navy,
    onPrimaryContainer = Mint,

    background = DarkBackground,
    onBackground = DarkTextPrimary,

    surface = DarkSurface,
    onSurface = DarkTextPrimary,

    surfaceVariant = Color(0xFF293B49),
    onSurfaceVariant = DarkTextSecondary,

    error = DarkError,
    onError = Color(0xFF690005)
)

@Composable
fun DeBriefTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
