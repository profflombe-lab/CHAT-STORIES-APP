package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = OnTerracotta,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = OnTerracottaContainer,
    secondary = ForestSecondary,
    onSecondary = OnForest,
    secondaryContainer = ForestContainer,
    onSecondaryContainer = OnForestContainer,
    tertiary = BrassTertiary,
    onTertiary = OnBrass,
    tertiaryContainer = BrassContainer,
    onTertiaryContainer = OnBrassContainer,
    background = LinenBackground,
    onBackground = EspressoOnSurface,
    surface = CreamSurface,
    onSurface = EspressoOnSurface,
    surfaceVariant = SandSurfaceVariant,
    onSurfaceVariant = WalnutOnSurfaceVariant,
    surfaceContainerLowest = SandSurfaceContainerLowest,
    surfaceContainerLow = SandSurfaceContainerLow,
    surfaceContainer = SandSurfaceContainer,
    surfaceContainerHigh = SandSurfaceContainerHigh,
    surfaceContainerHighest = SandSurfaceContainerHighest,
    outline = LinenOutline,
    outlineVariant = LinenOutlineVariant,
    error = WarmError,
    onError = OnWarmError,
    errorContainer = WarmErrorContainer,
    onErrorContainer = OnWarmErrorContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkCoralPrimary,
    onPrimary = OnDarkCoral,
    primaryContainer = DarkCoralContainer,
    onPrimaryContainer = OnDarkCoralContainer,
    secondary = DarkSageSecondary,
    onSecondary = OnDarkSage,
    secondaryContainer = DarkSageContainer,
    onSecondaryContainer = OnDarkSageContainer,
    tertiary = DarkAmberTertiary,
    onTertiary = OnDarkAmber,
    tertiaryContainer = DarkAmberContainer,
    onTertiaryContainer = OnDarkAmberContainer,
    background = CocoaBackground,
    onBackground = IvoryOnSurface,
    surface = EspressoSurface,
    onSurface = IvoryOnSurface,
    surfaceVariant = CocoaSurfaceVariant,
    onSurfaceVariant = TaupeOnSurfaceVariant,
    surfaceContainerLowest = CocoaSurfaceContainerLowest,
    surfaceContainerLow = CocoaSurfaceContainerLow,
    surfaceContainer = CocoaSurfaceContainer,
    surfaceContainerHigh = CocoaSurfaceContainerHigh,
    surfaceContainerHighest = CocoaSurfaceContainerHighest,
    outline = CocoaOutline,
    outlineVariant = CocoaOutlineVariant
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

enum class ThemeMode { SYSTEM, LIGHT, DARK }

@Composable
fun BetweenUsTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
