package com.kreggscode.finnishalphabets.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = GradientMid,
    secondary = NordicTeal,
    tertiary = AccentPink,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = FinnishWhite,
    onSecondary = FinnishWhite,
    onTertiary = FinnishWhite,
    onBackground = DarkOnSurface,
    onSurface = DarkOnSurface,
)

private val LightColorScheme = lightColorScheme(
    primary = FinnishBlue,
    secondary = NordicTeal,
    tertiary = AccentPink,
    background = LightBackground,
    surface = LightSurface,
    onPrimary = FinnishWhite,
    onSecondary = FinnishWhite,
    onTertiary = FinnishWhite,
    onBackground = LightOnSurface,
    onSurface = LightOnSurface,
)

@Composable
fun FinnishAlphabetsAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            window.navigationBarColor = android.graphics.Color.TRANSPARENT
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
