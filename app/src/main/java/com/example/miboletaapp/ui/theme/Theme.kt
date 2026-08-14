package com.example.miboletaapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = PinkPastel,
    secondary = PeachPastel,
    background = LavenderSoft,
    surface = WhitePure,
    onPrimary = DarkSoft,
    onSecondary = DarkSoft,
    onBackground = DarkSoft,
    onSurface = DarkSoft,
    primaryContainer = PinkPastel.copy(alpha = 0.3f),
    secondaryContainer = PeachPastel.copy(alpha = 0.3f)
)

val KawaiiShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(24.dp),
    large = RoundedCornerShape(32.dp),
    extraLarge = RoundedCornerShape(40.dp)
)

@Composable
fun MiBoletaAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Kawaii theme is mostly light, so we force light color scheme for now
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = KawaiiShapes,
        content = content
    )
}
