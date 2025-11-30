package com.example.level_up.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Definimos que el esquema de colores SIEMPRE use tus colores oscuros
private val GamerColorScheme = darkColorScheme(
    primary = NeonGreen,
    secondary = NeonBlue,
    background = BlackBackground,
    surface = SurfaceDark,
    onPrimary = BlackBackground,
    onBackground = TextWhite,
    onSurface = TextWhite
)

@Composable
fun Level_upTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color lo desactivamos para que no use los colores de Android del usuario
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = GamerColorScheme

    // Esto pinta la barra de estado (donde está la hora y batería) de negro
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = BlackBackground.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}