package com.example.a216664_drnorijal_lab3.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = PrimaryTurquoise,
    onPrimary = OnPrimaryWhite,
    primaryContainer = PrimaryContainerMint,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryMint,
    secondaryContainer = SecondaryContainerSoft,
    onSecondaryContainer = OnSecondaryContainerDark,
    background = BackgroundCream,
    onBackground = OnBackgroundDark,
    surface = SurfaceCreamCard,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantCard,
    onSurfaceVariant = OnSurfaceVariantMuted,
    outline = OutlineBorder
)

@Composable
fun ShareBitesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}