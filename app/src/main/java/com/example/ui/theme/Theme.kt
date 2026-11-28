package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = RoyalBlueLight,
    onPrimary = Color.White,
    primaryContainer = RoyalBlueContainerDark,
    onPrimaryContainer = Color(0xFFDCE6FF),
    secondary = GoldBright,
    onSecondary = NavyDeep,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = GoldContainer,
    tertiary = Color(0xFF38BDF8),
    onTertiary = NavyDeep,
    background = NavyDarkSurface,
    onBackground = DarkOnSurface,
    surface = NavyCardDark,
    onSurface = DarkOnSurface,
    surfaceVariant = NavyElevatedDark,
    onSurfaceVariant = MutedTextDark,
    outline = Color(0xFF2B4A85),
    error = Color(0xFFF87171),
    onError = NavyDeep
)

private val LightColorScheme = lightColorScheme(
    primary = NavyDeep,
    onPrimary = Color.White,
    primaryContainer = RoyalBlueContainer,
    onPrimaryContainer = NavyDeep,
    secondary = GoldAccent,
    onSecondary = Color.White,
    secondaryContainer = GoldContainer,
    onSecondaryContainer = Color(0xFF4D3200),
    tertiary = RoyalBlue,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = MutedTextLight,
    outline = Color(0xFFCBD5E1),
    error = ErrorRed,
    onError = Color.White
)

private val PortalShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun HimalayaPortalTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    useNastaliq: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = createAppTypography(useNastaliq = useNastaliq)

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = PortalShapes,
            content = content
        )
    }
}
