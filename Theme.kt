package com.gedion.soilintelligence.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AgriculturalColorScheme = lightColorScheme(
    primary = PrimaryGreen,
    onPrimary = OnPrimaryWhite,
    primaryContainer = PrimaryContainerGreen,
    onPrimaryContainer = OnPrimaryContainerGreen,
    secondary = SecondaryEarth,
    onSecondary = OnSecondaryWhite,
    secondaryContainer = SecondaryContainerSage,
    onSecondaryContainer = OnSecondaryContainerSage,
    tertiary = TertiarySoilBrown,
    onTertiary = OnTertiaryWhite,
    tertiaryContainer = TertiaryContainerWarm,
    onTertiaryContainer = OnTertiaryContainerWarm,
    background = BackgroundField,
    onBackground = OnBackgroundInk,
    surface = SurfaceCard,
    onSurface = OnBackgroundInk,
    surfaceVariant = SurfaceVariantMist,
    onSurfaceVariant = OnSurfaceVariantMuted,
    outline = OutlineHairline,
    error = ErrorRed,
    errorContainer = ErrorContainerRed
)

@Composable
fun GedionSoilTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AgriculturalColorScheme,
        typography = GedionTypography,
        content = content
    )
}
