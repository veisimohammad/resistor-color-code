package com.example.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.BandBlackBase
import com.example.ui.theme.BandBlackHighlight
import com.example.ui.theme.BandBlackShadow
import com.example.ui.theme.BandBlueBase
import com.example.ui.theme.BandBlueHighlight
import com.example.ui.theme.BandBlueShadow
import com.example.ui.theme.BandBrownBase
import com.example.ui.theme.BandBrownHighlight
import com.example.ui.theme.BandBrownShadow
import com.example.ui.theme.BandGoldBase
import com.example.ui.theme.BandGoldHighlight
import com.example.ui.theme.BandGoldShadow
import com.example.ui.theme.BandGrayBase
import com.example.ui.theme.BandGrayHighlight
import com.example.ui.theme.BandGrayShadow
import com.example.ui.theme.BandGreenBase
import com.example.ui.theme.BandGreenHighlight
import com.example.ui.theme.BandGreenShadow
import com.example.ui.theme.BandOrangeBase
import com.example.ui.theme.BandOrangeHighlight
import com.example.ui.theme.BandOrangeShadow
import com.example.ui.theme.BandRedBase
import com.example.ui.theme.BandRedHighlight
import com.example.ui.theme.BandRedShadow
import com.example.ui.theme.BandSilverBase
import com.example.ui.theme.BandSilverHighlight
import com.example.ui.theme.BandSilverShadow
import com.example.ui.theme.BandVioletBase
import com.example.ui.theme.BandVioletHighlight
import com.example.ui.theme.BandVioletShadow
import com.example.ui.theme.BandWhiteBase
import com.example.ui.theme.BandWhiteHighlight
import com.example.ui.theme.BandWhiteShadow
import com.example.ui.theme.BandYellowBase
import com.example.ui.theme.BandYellowHighlight
import com.example.ui.theme.BandYellowShadow
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * Standard 12 resistor band colors following IEC 60062.
 */
enum class ResistorColor(
    @StringRes val nameRes: Int,
    val englishName: String,
    val digit: Int?,
    val multiplier: Double,
    val multiplierLabel: String,
    val tolerancePercent: Double?,
    val toleranceLabel: String?,
    val tempCoPpm: Int?,
    val tempCoLabel: String?,
    val baseColor: Color,
    val highlightColor: Color,
    val shadowColor: Color,
    val isMetallic: Boolean = false,
    val needsDarkText: Boolean = false,
) {
    BLACK(
        nameRes = R.string.color_black,
        englishName = "Black",
        digit = 0,
        multiplier = 1.0,
        multiplierLabel = "×1 Ω",
        tolerancePercent = null,
        toleranceLabel = null,
        tempCoPpm = 250,
        tempCoLabel = "250 ppm/K",
        baseColor = BandBlackBase,
        highlightColor = BandBlackHighlight,
        shadowColor = BandBlackShadow,
    ),
    BROWN(
        nameRes = R.string.color_brown,
        englishName = "Brown",
        digit = 1,
        multiplier = 10.0,
        multiplierLabel = "×10 Ω",
        tolerancePercent = 1.0,
        toleranceLabel = "±1%",
        tempCoPpm = 100,
        tempCoLabel = "100 ppm/K",
        baseColor = BandBrownBase,
        highlightColor = BandBrownHighlight,
        shadowColor = BandBrownShadow,
    ),
    RED(
        nameRes = R.string.color_red,
        englishName = "Red",
        digit = 2,
        multiplier = 100.0,
        multiplierLabel = "×100 Ω",
        tolerancePercent = 2.0,
        toleranceLabel = "±2%",
        tempCoPpm = 50,
        tempCoLabel = "50 ppm/K",
        baseColor = BandRedBase,
        highlightColor = BandRedHighlight,
        shadowColor = BandRedShadow,
    ),
    ORANGE(
        nameRes = R.string.color_orange,
        englishName = "Orange",
        digit = 3,
        multiplier = 1_000.0,
        multiplierLabel = "×1 kΩ",
        tolerancePercent = null,
        toleranceLabel = null,
        tempCoPpm = 15,
        tempCoLabel = "15 ppm/K",
        baseColor = BandOrangeBase,
        highlightColor = BandOrangeHighlight,
        shadowColor = BandOrangeShadow,
    ),
    YELLOW(
        nameRes = R.string.color_yellow,
        englishName = "Yellow",
        digit = 4,
        multiplier = 10_000.0,
        multiplierLabel = "×10 kΩ",
        tolerancePercent = null,
        toleranceLabel = null,
        tempCoPpm = 25,
        tempCoLabel = "25 ppm/K",
        baseColor = BandYellowBase,
        highlightColor = BandYellowHighlight,
        shadowColor = BandYellowShadow,
        needsDarkText = true,
    ),
    GREEN(
        nameRes = R.string.color_green,
        englishName = "Green",
        digit = 5,
        multiplier = 100_000.0,
        multiplierLabel = "×100 kΩ",
        tolerancePercent = 0.5,
        toleranceLabel = "±0.5%",
        tempCoPpm = 20,
        tempCoLabel = "20 ppm/K",
        baseColor = BandGreenBase,
        highlightColor = BandGreenHighlight,
        shadowColor = BandGreenShadow,
    ),
    BLUE(
        nameRes = R.string.color_blue,
        englishName = "Blue",
        digit = 6,
        multiplier = 1_000_000.0,
        multiplierLabel = "×1 MΩ",
        tolerancePercent = 0.25,
        toleranceLabel = "±0.25%",
        tempCoPpm = 10,
        tempCoLabel = "10 ppm/K",
        baseColor = BandBlueBase,
        highlightColor = BandBlueHighlight,
        shadowColor = BandBlueShadow,
    ),
    VIOLET(
        nameRes = R.string.color_violet,
        englishName = "Violet",
        digit = 7,
        multiplier = 10_000_000.0,
        multiplierLabel = "×10 MΩ",
        tolerancePercent = 0.1,
        toleranceLabel = "±0.1%",
        tempCoPpm = 5,
        tempCoLabel = "5 ppm/K",
        baseColor = BandVioletBase,
        highlightColor = BandVioletHighlight,
        shadowColor = BandVioletShadow,
    ),
    GRAY(
        nameRes = R.string.color_gray,
        englishName = "Gray",
        digit = 8,
        multiplier = 100_000_000.0,
        multiplierLabel = "×100 MΩ",
        tolerancePercent = 0.05,
        toleranceLabel = "±0.05%",
        tempCoPpm = 1,
        tempCoLabel = "1 ppm/K",
        baseColor = BandGrayBase,
        highlightColor = BandGrayHighlight,
        shadowColor = BandGrayShadow,
    ),
    WHITE(
        nameRes = R.string.color_white,
        englishName = "White",
        digit = 9,
        multiplier = 1_000_000_000.0,
        multiplierLabel = "×1 GΩ",
        tolerancePercent = null,
        toleranceLabel = null,
        tempCoPpm = null,
        tempCoLabel = null,
        baseColor = BandWhiteBase,
        highlightColor = BandWhiteHighlight,
        shadowColor = BandWhiteShadow,
        needsDarkText = true,
    ),
    GOLD(
        nameRes = R.string.color_gold,
        englishName = "Gold",
        digit = null,
        multiplier = 0.1,
        multiplierLabel = "×0.1 Ω",
        tolerancePercent = 5.0,
        toleranceLabel = "±5%",
        tempCoPpm = null,
        tempCoLabel = null,
        baseColor = BandGoldBase,
        highlightColor = BandGoldHighlight,
        shadowColor = BandGoldShadow,
        isMetallic = true,
        needsDarkText = true,
    ),
    SILVER(
        nameRes = R.string.color_silver,
        englishName = "Silver",
        digit = null,
        multiplier = 0.01,
        multiplierLabel = "×0.01 Ω",
        tolerancePercent = 10.0,
        toleranceLabel = "±10%",
        tempCoPpm = null,
        tempCoLabel = null,
        baseColor = BandSilverBase,
        highlightColor = BandSilverHighlight,
        shadowColor = BandSilverShadow,
        isMetallic = true,
        needsDarkText = true,
    );

    companion object {
        val digitColors: List<ResistorColor> = entries.filter { it.digit != null }
        val firstDigitColors: List<ResistorColor> = entries.filter { it.digit != null && it.digit > 0 }
        val multiplierColors: List<ResistorColor> = entries.toList()
        val toleranceColors: List<ResistorColor> = entries.filter { it.tolerancePercent != null }
        val tempCoColors: List<ResistorColor> = entries.filter { it.tempCoPpm != null }

        fun fromDigit(d: Int): ResistorColor =
            entries.firstOrNull { it.digit == d } ?: BLACK

        fun fromMultiplierExponent(exp: Int): ResistorColor? = when (exp) {
            -2 -> SILVER
            -1 -> GOLD
            0 -> BLACK
            1 -> BROWN
            2 -> RED
            3 -> ORANGE
            4 -> YELLOW
            5 -> GREEN
            6 -> BLUE
            7 -> VIOLET
            8 -> GRAY
            9 -> WHITE
            else -> null
        }
    }
}

enum class BandCount(val count: Int, @StringRes val labelRes: Int) {
    FOUR(4, R.string.band_4),
    FIVE(5, R.string.band_5),
    SIX(6, R.string.band_6);

    fun roles(): List<BandRole> = when (this) {
        FOUR -> listOf(BandRole.DIGIT_1, BandRole.DIGIT_2, BandRole.MULTIPLIER, BandRole.TOLERANCE)
        FIVE -> listOf(
            BandRole.DIGIT_1,
            BandRole.DIGIT_2,
            BandRole.DIGIT_3,
            BandRole.MULTIPLIER,
            BandRole.TOLERANCE,
        )
        SIX -> listOf(
            BandRole.DIGIT_1,
            BandRole.DIGIT_2,
            BandRole.DIGIT_3,
            BandRole.MULTIPLIER,
            BandRole.TOLERANCE,
            BandRole.TEMP_CO,
        )
    }

    fun defaultBands(): List<ResistorColor> = when (this) {
        FOUR -> listOf(ResistorColor.BROWN, ResistorColor.BLACK, ResistorColor.RED, ResistorColor.GOLD)
        FIVE -> listOf(
            ResistorColor.BROWN,
            ResistorColor.BLACK,
            ResistorColor.BLACK,
            ResistorColor.BROWN,
            ResistorColor.BROWN,
        )
        SIX -> listOf(
            ResistorColor.BROWN,
            ResistorColor.BLACK,
            ResistorColor.BLACK,
            ResistorColor.BROWN,
            ResistorColor.BROWN,
            ResistorColor.BROWN,
        )
    }
}

enum class BandRole(@StringRes val labelRes: Int) {
    DIGIT_1(R.string.band_digit_1),
    DIGIT_2(R.string.band_digit_2),
    DIGIT_3(R.string.band_digit_3),
    MULTIPLIER(R.string.band_multiplier),
    TOLERANCE(R.string.band_tolerance),
    TEMP_CO(R.string.band_tempco);

    fun allowedColors(): List<ResistorColor> = when (this) {
        DIGIT_1 -> ResistorColor.firstDigitColors
        DIGIT_2, DIGIT_3 -> ResistorColor.digitColors
        MULTIPLIER -> ResistorColor.multiplierColors
        TOLERANCE -> ResistorColor.toleranceColors
        TEMP_CO -> ResistorColor.tempCoColors
    }

    fun badgeValue(color: ResistorColor): String = when (this) {
        DIGIT_1, DIGIT_2, DIGIT_3 -> color.digit?.toString() ?: "—"
        MULTIPLIER -> color.multiplierLabel
        TOLERANCE -> color.toleranceLabel ?: "—"
        TEMP_CO -> color.tempCoPpm?.let { "$it ppm" } ?: "—"
    }
}

enum class ResistanceUnit(
    val factor: Double,
    @StringRes val labelRes: Int,
    @StringRes val shortRes: Int,
) {
    OHM(1.0, R.string.unit_ohm, R.string.unit_ohm_short),
    KILO_OHM(1_000.0, R.string.unit_kohm, R.string.unit_kohm_short),
    MEGA_OHM(1_000_000.0, R.string.unit_mohm, R.string.unit_mohm_short),
}

enum class ChartFilter(@StringRes val labelRes: Int) {
    ALL(R.string.chart_filter_all),
    DIGITS(R.string.chart_filter_digits),
    TOLERANCE(R.string.chart_filter_tolerance),
    TEMP_CO(R.string.chart_filter_tempco),
}

enum class AppScreen(val route: String) {
    DASHBOARD("dashboard"),
    CALCULATOR("calculator"),
    CONVERTER("converter"),
    COLOR_CHART("color_chart"),
    ABOUT("about"),
}

data class CalculationResult(
    val ohms: Double,
    val kilohms: Double,
    val megohms: Double,
    val smartDisplay: String,
    val ohmsDisplay: String,
    val kilohmsDisplay: String,
    val megohmsDisplay: String,
    val toleranceLabel: String,
    val tolerancePercent: Double,
    val tempCoLabel: String?,
    val rangeDisplay: String,
)

sealed interface ConversionResult {
    data class Success(
        val bands: List<ResistorColor>,
        val requestedOhms: Double,
        val actualOhms: Double,
        val isRounded: Boolean,
        val calculation: CalculationResult,
    ) : ConversionResult

    data object InvalidInput : ConversionResult
    data object OutOfRange : ConversionResult
}

data class QuickPreset(
    val label: String,
    val value: String,
    val unit: ResistanceUnit,
)

object ResistorCalculatorEngine {

    val commonPresets = listOf(
        QuickPreset("220 Ω", "220", ResistanceUnit.OHM),
        QuickPreset("330 Ω", "330", ResistanceUnit.OHM),
        QuickPreset("470 Ω", "470", ResistanceUnit.OHM),
        QuickPreset("1 kΩ", "1", ResistanceUnit.KILO_OHM),
        QuickPreset("4.7 kΩ", "4.7", ResistanceUnit.KILO_OHM),
        QuickPreset("10 kΩ", "10", ResistanceUnit.KILO_OHM),
        QuickPreset("47 kΩ", "47", ResistanceUnit.KILO_OHM),
        QuickPreset("100 kΩ", "100", ResistanceUnit.KILO_OHM),
        QuickPreset("1 MΩ", "1", ResistanceUnit.MEGA_OHM),
    )

    fun calculate(bandCount: BandCount, bands: List<ResistorColor>): CalculationResult {
        val safeBands = if (bands.size == bandCount.count) bands else bandCount.defaultBands()
        val significantValue: Double
        val multiplierColor: ResistorColor
        val toleranceColor: ResistorColor
        val tempCoColor: ResistorColor?

        when (bandCount) {
            BandCount.FOUR -> {
                val d1 = safeBands[0].digit ?: 1
                val d2 = safeBands[1].digit ?: 0
                significantValue = (d1 * 10 + d2).toDouble()
                multiplierColor = safeBands[2]
                toleranceColor = safeBands[3]
                tempCoColor = null
            }
            BandCount.FIVE -> {
                val d1 = safeBands[0].digit ?: 1
                val d2 = safeBands[1].digit ?: 0
                val d3 = safeBands[2].digit ?: 0
                significantValue = (d1 * 100 + d2 * 10 + d3).toDouble()
                multiplierColor = safeBands[3]
                toleranceColor = safeBands[4]
                tempCoColor = null
            }
            BandCount.SIX -> {
                val d1 = safeBands[0].digit ?: 1
                val d2 = safeBands[1].digit ?: 0
                val d3 = safeBands[2].digit ?: 0
                significantValue = (d1 * 100 + d2 * 10 + d3).toDouble()
                multiplierColor = safeBands[3]
                toleranceColor = safeBands[4]
                tempCoColor = safeBands[5]
            }
        }

        val ohms = significantValue * multiplierColor.multiplier
        val kilohms = ohms / 1_000.0
        val megohms = ohms / 1_000_000.0
        val tolPercent = toleranceColor.tolerancePercent ?: 5.0
        val tolLabel = toleranceColor.toleranceLabel ?: "±5%"
        val minOhms = ohms * (1.0 - tolPercent / 100.0)
        val maxOhms = ohms * (1.0 + tolPercent / 100.0)

        return CalculationResult(
            ohms = ohms,
            kilohms = kilohms,
            megohms = megohms,
            smartDisplay = formatSmartOhms(ohms),
            ohmsDisplay = "${formatUnitNumber(ohms)} Ω",
            kilohmsDisplay = "${formatUnitNumber(kilohms)} kΩ",
            megohmsDisplay = "${formatUnitNumber(megohms)} MΩ",
            toleranceLabel = tolLabel,
            tolerancePercent = tolPercent,
            tempCoLabel = tempCoColor?.tempCoLabel,
            rangeDisplay = "${formatSmartOhms(minOhms)}  –  ${formatSmartOhms(maxOhms)}",
        )
    }

    fun normalizeNumericInput(raw: String): String {
        val sb = StringBuilder(raw.length)
        for (ch in raw.trim()) {
            when (ch) {
                in '۰'..'۹' -> sb.append(('0'.code + (ch.code - '۰'.code)).toChar())
                in '٠'..'٩' -> sb.append(('0'.code + (ch.code - '٠'.code)).toChar())
                '٫', ',', '/' -> sb.append('.')
                in '0'..'9', '.' -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun convertToBands(
        rawInput: String,
        unit: ResistanceUnit,
        bandCount: BandCount,
        tolerance: ResistorColor,
        tempCo: ResistorColor,
    ): ConversionResult {
        val normalized = normalizeNumericInput(rawInput)
        val parsed = normalized.toDoubleOrNull() ?: return ConversionResult.InvalidInput
        if (!parsed.isFinite() || parsed <= 0.0) return ConversionResult.InvalidInput

        val targetOhms = parsed * unit.factor
        val sigDigits = if (bandCount == BandCount.FOUR) 2 else 3
        val minOhms = if (sigDigits == 2) 0.10 else 1.0
        val maxOhms = if (sigDigits == 2) 99_000_000_000.0 else 999_000_000_000.0

        if (targetOhms < minOhms - 1e-9 || targetOhms > maxOhms * 1.0001) {
            return ConversionResult.OutOfRange
        }

        val logVal = floor(log10(targetOhms)).toInt()
        var exponent = logVal - (sigDigits - 1)
        var mantissa = (targetOhms / 10.0.pow(exponent)).roundToInt()

        val upperMantissa = if (sigDigits == 2) 100 else 1000
        val lowerMantissa = if (sigDigits == 2) 10 else 100

        if (mantissa >= upperMantissa) {
            mantissa /= 10
            exponent += 1
        } else if (mantissa < lowerMantissa && exponent > -2) {
            mantissa *= 10
            exponent -= 1
        }

        if (exponent < -2 || exponent > 9) {
            return ConversionResult.OutOfRange
        }

        val multiplierColor = ResistorColor.fromMultiplierExponent(exponent)
            ?: return ConversionResult.OutOfRange

        val safeTolerance = if (tolerance.tolerancePercent != null) tolerance else ResistorColor.GOLD
        val safeTempCo = if (tempCo.tempCoPpm != null) tempCo else ResistorColor.BROWN

        val bands = if (sigDigits == 2) {
            val d1 = (mantissa / 10).coerceIn(1, 9)
            val d2 = (mantissa % 10).coerceIn(0, 9)
            listOf(
                ResistorColor.fromDigit(d1),
                ResistorColor.fromDigit(d2),
                multiplierColor,
                safeTolerance,
            )
        } else {
            val d1 = (mantissa / 100).coerceIn(1, 9)
            val d2 = ((mantissa / 10) % 10).coerceIn(0, 9)
            val d3 = (mantissa % 10).coerceIn(0, 9)
            buildList {
                add(ResistorColor.fromDigit(d1))
                add(ResistorColor.fromDigit(d2))
                add(ResistorColor.fromDigit(d3))
                add(multiplierColor)
                add(safeTolerance)
                if (bandCount == BandCount.SIX) add(safeTempCo)
            }
        }

        val calc = calculate(bandCount, bands)
        val relativeError = abs(calc.ohms - targetOhms) / targetOhms
        val isRounded = relativeError > 0.0005

        return ConversionResult.Success(
            bands = bands,
            requestedOhms = targetOhms,
            actualOhms = calc.ohms,
            isRounded = isRounded,
            calculation = calc,
        )
    }

    fun formatSmartOhms(ohms: Double): String {
        return when {
            ohms >= 1_000_000_000.0 -> "${trimDecimals(ohms / 1_000_000_000.0, 3)} GΩ"
            ohms >= 1_000_000.0 -> "${trimDecimals(ohms / 1_000_000.0, 3)} MΩ"
            ohms >= 1_000.0 -> "${trimDecimals(ohms / 1_000.0, 3)} kΩ"
            else -> "${trimDecimals(ohms, 2)} Ω"
        }
    }

    fun formatUnitNumber(value: Double): String {
        return when {
            value == 0.0 -> "0"
            value >= 1_000_000_000.0 -> String.format(Locale.US, "%.2e", value)
            value >= 1_000.0 -> {
                val formatted = trimDecimals(value, 2)
                addThousandsSeparators(formatted)
            }
            value >= 1.0 -> trimDecimals(value, 3)
            value >= 0.001 -> trimDecimals(value, 5)
            value >= 0.000001 -> trimDecimals(value, 7)
            else -> String.format(Locale.US, "%.2e", value)
        }
    }

    private fun trimDecimals(value: Double, maxDecimals: Int): String {
        val pattern = "%.${maxDecimals}f"
        val raw = String.format(Locale.US, pattern, value)
        return if (raw.contains('.')) {
            raw.trimEnd('0').trimEnd('.')
        } else {
            raw
        }
    }

    private fun addThousandsSeparators(numeric: String): String {
        val parts = numeric.split('.')
        val intPart = parts[0]
        val grouped = intPart.reversed().chunked(3).joinToString(",").reversed()
        return if (parts.size > 1) "$grouped.${parts[1]}" else grouped
    }
}
