package br.com.apprh.presentation.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = RhNavy700,
    onPrimaryContainer = RhNavy100,
    secondary = MultiPurple400,
    onSecondary = RhWhite,
    secondaryContainer = MultiPurple700,
    onSecondaryContainer = MultiPurple300,
    tertiary = RhSuccess500,
    onTertiary = RhWhite,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = RhGray400,
    outline = DarkOutline,
    outlineVariant = Color(0xFF1C2E52),
    error = RhError500,
    onError = RhWhite,
    errorContainer = Color(0xFF3B0A0A),
    onErrorContainer = RhError100,
    inverseSurface = RhGray100,
    inverseOnSurface = RhGray900,
    inversePrimary = RhNavy500,
    scrim = Color(0xCC000000),
    surfaceTint = DarkPrimary
)

private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = RhNavy50,
    onPrimaryContainer = RhNavy700,
    secondary = MultiPurple500,
    onSecondary = RhWhite,
    secondaryContainer = MultiPurple100,
    onSecondaryContainer = MultiPurple600,
    tertiary = RhSuccess500,
    onTertiary = RhWhite,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = RhGray600,
    outline = LightOutline,
    outlineVariant = RhGray200,
    error = RhError500,
    onError = RhWhite,
    errorContainer = RhError100,
    onErrorContainer = Color(0xFF7F1D1D),
    inverseSurface = RhGray900,
    inverseOnSurface = RhGray100,
    inversePrimary = RhNavy200,
    scrim = Color(0x99000000),
    surfaceTint = LightPrimary
)

@Composable
fun AppRhTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? android.app.Activity)?.window ?: return@SideEffect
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
        typography = RhTypography,
        shapes = RhShapes,
        content = content
    )
}
