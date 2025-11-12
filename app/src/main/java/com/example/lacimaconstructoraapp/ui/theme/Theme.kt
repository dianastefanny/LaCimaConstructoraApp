package com.example.lacimaconstructoraapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Colores personalizados de La Cima Constructora
private val DarkColorScheme = darkColorScheme(
    primary = VerdePrincipal,
    secondary = VerdeClaro,
    background = Negro,
    surface = Color(0xFF1B1B1B),
    onPrimary = Blanco,
    onSecondary = Negro,
    onBackground = Blanco,
    onSurface = Blanco
)

private val LightColorScheme = lightColorScheme(
    primary = VerdePrincipal,
    secondary = VerdeClaro,
    background = FondoCeleste,
    surface = Blanco,
    onPrimary = Blanco,
    onSecondary = Negro,
    onBackground = Negro,
    onSurface = Negro
)

// 🌈 Aplicación del tema general
@Composable
fun LaCimaConstructoraAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}