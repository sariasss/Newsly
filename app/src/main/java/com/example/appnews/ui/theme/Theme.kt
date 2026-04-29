package com.example.appnews.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary          = RosaAccent,
    onPrimary        = Color.White,
    secondary        = Color(0xFFCE93D8),
    onSecondary      = Color.White,
    background       = FondoDia,
    onBackground     = TextoPrimario,
    surface          = Color.White,
    onSurface        = TextoPrimario,
    surfaceVariant   = TinteRosa,
    onSurfaceVariant = TextoSecundario,
    outline          = DividerRosa,
)

private val DarkColorScheme = darkColorScheme(
    primary          = RosaAccentNoche,
    onPrimary        = Color.Black,
    secondary        = Color(0xFFCE93D8),
    onSecondary      = Color.Black,
    background       = FondoNoche,
    onBackground     = Color.White,
    surface          = SuperficieNoche,
    onSurface        = Color.White,
    surfaceVariant   = Color(0xFF2C1B22),
    onSurfaceVariant = Color(0xFFBBBBBB),
    outline          = Color(0xFF3A2530),
)

@Composable
fun AppNewsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}