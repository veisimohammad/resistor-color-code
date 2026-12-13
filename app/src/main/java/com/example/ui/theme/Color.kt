package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

// Modern electronics palette (accent colors tuned for WCAG AA contrast on light surfaces)
val DeepNavy = Color(0xFF131F3D)
val DeepNavyElevated = Color(0xFF1B2B52)
val DeepNavyCard = Color(0xFF213462)
val DeepNavyHighest = Color(0xFF2A4178)

val ElectricBlue = Color(0xFF2563EB)
val ElectricBlueLight = Color(0xFF4F8BFF)
val ElectricBlueSoft = Color(0xFFE0ECFF)

val SkyAzure = Color(0xFF0EA5E9)
val BrightCyan = Color(0xFF22D3EE)
val BrightCyanDeep = Color(0xFF0E7490)

val MetallicGold = Color(0xFFFBBF24)
val MetallicGoldDeep = Color(0xFFB45309)

val IceWhite = Color(0xFFF6F9FF)
val PureWhite = Color(0xFFFFFFFF)

// Secondary Vivid Accents
val ElectronicPurple = Color(0xFF6D4AFF)
val ElectronicPurpleBright = Color(0xFFA78BFA)
val ElectronicPurpleLight = Color(0xFFF0ECFF)
val EmeraldGreen = Color(0xFF10B981)
val EmeraldGreenBright = Color(0xFF34D399)
val EmeraldGreenDeep = Color(0xFF047857)
val LightGray = Color(0xFFEBF1FA)
val DarkSlate = Color(0xFF1E293B)
val MutedSlateLight = Color(0xFF5B6B86)
val MutedSlateDark = Color(0xFFB4C4E0)
val SoftErrorLight = Color(0xFFE11D48)
val SoftErrorDark = Color(0xFFFB7185)

// Realistic Resistor Body Colors
val CeramicBeigeHighlight = Color(0xFFFFF0D4)
val CeramicBeigeBase = Color(0xFFE6C596)
val CeramicBeigeMid = Color(0xFFD1AA76)
val CeramicBeigeShadow = Color(0xFF967247)
val CeramicBeigeRim = Color(0xFF735432)

val MetalLeadHighlight = Color(0xFFFAFCFF)
val MetalLeadBase = Color(0xFFC8D1DE)
val MetalLeadShadow = Color(0xFF687486)

// IEC 60062 Resistor Band Colors (Base, Specular Highlight, Cylindrical Shadow)
val BandBlackBase = Color(0xFF1C2026)
val BandBlackHighlight = Color(0xFF4A5260)
val BandBlackShadow = Color(0xFF090B0E)

val BandBrownBase = Color(0xFF7A4420)
val BandBrownHighlight = Color(0xFFA96A3F)
val BandBrownShadow = Color(0xFF45240E)

val BandRedBase = Color(0xFFDC2626)
val BandRedHighlight = Color(0xFFFF6B6B)
val BandRedShadow = Color(0xFF8C1111)

val BandOrangeBase = Color(0xFFF97316)
val BandOrangeHighlight = Color(0xFFFFB066)
val BandOrangeShadow = Color(0xFFA84604)

val BandYellowBase = Color(0xFFFACC15)
val BandYellowHighlight = Color(0xFFFFF08A)
val BandYellowShadow = Color(0xFFB08B05)

val BandGreenBase = Color(0xFF16A34A)
val BandGreenHighlight = Color(0xFF5CE08E)
val BandGreenShadow = Color(0xFF0D5E2C)

val BandBlueBase = Color(0xFF2563EB)
val BandBlueHighlight = Color(0xFF6EA4FF)
val BandBlueShadow = Color(0xFF123B94)

val BandVioletBase = Color(0xFF7C3AED)
val BandVioletHighlight = Color(0xFFB78BFF)
val BandVioletShadow = Color(0xFF461B8C)

val BandGrayBase = Color(0xFF7E8794)
val BandGrayHighlight = Color(0xFFB8C0CC)
val BandGrayShadow = Color(0xFF484E57)

val BandWhiteBase = Color(0xFFF7F9FC)
val BandWhiteHighlight = Color(0xFFFFFFFF)
val BandWhiteShadow = Color(0xFFC2CAD6)

val BandGoldBase = Color(0xFFEAB308)
val BandGoldHighlight = Color(0xFFFFEC94)
val BandGoldShadow = Color(0xFF8A6206)

val BandSilverBase = Color(0xFFBCC6D4)
val BandSilverHighlight = Color(0xFFF5F8FD)
val BandSilverShadow = Color(0xFF697485)

@Immutable
data class ExtendedColors(
    val cyan: Color,
    val gold: Color,
    val purple: Color,
    val emerald: Color,
    val cardSurface: Color,
    val cardSurfaceAlt: Color,
    val cardBorder: Color,
    val cardHighlight: Color,
    val circuitTrace: Color,
    val ambientGlowPrimary: Color,
    val ambientGlowSecondary: Color,
    val resistorStageStart: Color,
    val resistorStageEnd: Color,
    val subtleText: Color,
    val heroGradientStart: Color,
    val heroGradientMid: Color,
    val heroGradientEnd: Color,
    val heroSubtitleTint: Color,
    val shadowColor: Color,
)

val LightExtendedColors = ExtendedColors(
    cyan = BrightCyanDeep,
    gold = MetallicGoldDeep,
    purple = ElectronicPurple,
    emerald = EmeraldGreenDeep,
    cardSurface = PureWhite,
    cardSurfaceAlt = Color(0xFFF1F6FF),
    cardBorder = Color(0xFFDCE7F7),
    cardHighlight = Color(0xFFFFFFFF),
    circuitTrace = Color(0x162563EB),
    ambientGlowPrimary = Color(0x2238BDF8),
    ambientGlowSecondary = Color(0x18818CF8),
    resistorStageStart = Color(0xFFFFFFFF),
    resistorStageEnd = Color(0xFFECF4FF),
    subtleText = MutedSlateLight,
    heroGradientStart = Color(0xFF2563EB),
    heroGradientMid = Color(0xFF1D8CF8),
    heroGradientEnd = Color(0xFF06B6D4),
    heroSubtitleTint = Color(0xFFE0F9FF),
    shadowColor = Color(0x1A2563EB),
)

val DarkExtendedColors = ExtendedColors(
    cyan = BrightCyan,
    gold = MetallicGold,
    purple = ElectronicPurpleBright,
    emerald = EmeraldGreenBright,
    cardSurface = DeepNavyCard,
    cardSurfaceAlt = DeepNavyElevated,
    cardBorder = Color(0xFF354F85),
    cardHighlight = Color(0x3822D3EE),
    circuitTrace = Color(0x1E22D3EE),
    ambientGlowPrimary = Color(0x242563EB),
    ambientGlowSecondary = Color(0x1A22D3EE),
    resistorStageStart = Color(0xFF1E3261),
    resistorStageEnd = Color(0xFF132245),
    subtleText = MutedSlateDark,
    heroGradientStart = Color(0xFF1E40AF),
    heroGradientMid = Color(0xFF1D4ED8),
    heroGradientEnd = Color(0xFF0E7490),
    heroSubtitleTint = Color(0xFFCFFAFE),
    shadowColor = Color(0x55081024),
)
