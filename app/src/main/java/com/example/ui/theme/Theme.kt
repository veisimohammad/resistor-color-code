package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = ElectricBlueLight,
    onPrimary = PureWhite,
    primaryContainer = ElectricBlue,
    onPrimaryContainer = PureWhite,
    secondary = BrightCyan,
    onSecondary = DeepNavy,
    secondaryContainer = ColorTokens.DarkCyanContainer,
    onSecondaryContainer = BrightCyan,
    tertiary = MetallicGold,
    onTertiary = DeepNavy,
    tertiaryContainer = ColorTokens.DarkGoldContainer,
    onTertiaryContainer = MetallicGold,
    background = DeepNavy,
    onBackground = IceWhite,
    surface = DeepNavyElevated,
    onSurface = IceWhite,
    surfaceVariant = DeepNavyCard,
    onSurfaceVariant = MutedSlateDark,
    surfaceContainerLowest = DeepNavy,
    surfaceContainerLow = DeepNavyElevated,
    surfaceContainer = DeepNavyCard,
    surfaceContainerHigh = DeepNavyHighest,
    outline = ColorTokens.DarkOutline,
    outlineVariant = ColorTokens.DarkOutlineVariant,
    error = SoftErrorDark,
    onError = DeepNavy,
)

private val LightColorScheme = lightColorScheme(
    primary = ElectricBlue,
    onPrimary = PureWhite,
    primaryContainer = ElectricBlueSoft,
    onPrimaryContainer = DeepNavy,
    secondary = BrightCyanDeep,
    onSecondary = PureWhite,
    secondaryContainer = ColorTokens.LightCyanContainer,
    onSecondaryContainer = DeepNavy,
    tertiary = MetallicGoldDeep,
    onTertiary = PureWhite,
    tertiaryContainer = ColorTokens.LightGoldContainer,
    onTertiaryContainer = DeepNavy,
    background = IceWhite,
    onBackground = DeepNavy,
    surface = PureWhite,
    onSurface = DeepNavy,
    surfaceVariant = LightGray,
    onSurfaceVariant = DarkSlate,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = IceWhite,
    surfaceContainer = PureWhite,
    surfaceContainerHigh = LightGray,
    outline = ColorTokens.LightOutline,
    outlineVariant = ColorTokens.LightOutlineVariant,
    error = SoftErrorLight,
    onError = PureWhite,
)

private object ColorTokens {
    val DarkCyanContainer = androidx.compose.ui.graphics.Color(0xFF0E475C)
    val DarkGoldContainer = androidx.compose.ui.graphics.Color(0xFF473714)
    val DarkOutline = androidx.compose.ui.graphics.Color(0xFF47649E)
    val DarkOutlineVariant = androidx.compose.ui.graphics.Color(0xFF2D4373)
    val LightCyanContainer = androidx.compose.ui.graphics.Color(0xFFD9FAFC)
    val LightGoldContainer = androidx.compose.ui.graphics.Color(0xFFFEF3C7)
    val LightOutline = androidx.compose.ui.graphics.Color(0xFFCBD8EE)
    val LightOutlineVariant = androidx.compose.ui.graphics.Color(0xFFE3ECF9)
}

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

object ResistorAppTheme {
    val extended: ExtendedColors
        @Composable get() = LocalExtendedColors.current
}

@Composable
fun ResistorTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content,
        )
    }
}
