package com.mediocreatbest.nope.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val NopeDarkColorScheme = darkColorScheme(
    primary = NopeRed,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = NopeRedContainer,
    onPrimaryContainer = androidx.compose.ui.graphics.Color.White,
    secondary = NopeRedDark,
    onSecondary = androidx.compose.ui.graphics.Color.White,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    error = NopeRed,
)

@Composable
fun NopeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NopeDarkColorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}
