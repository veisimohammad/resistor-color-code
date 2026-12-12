package com.example

import com.example.model.BandCount
import com.example.model.ConversionResult
import com.example.model.ResistanceUnit
import com.example.model.ResistorCalculatorEngine
import com.example.model.ResistorColor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ResistorCalculatorEngineTest {
    private val brown = ResistorColor.BROWN

    @Test fun calculatesCommonFourBandValues() {
        val cases = listOf(
            listOf(ResistorColor.RED, ResistorColor.RED, ResistorColor.BROWN, ResistorColor.GOLD) to 220.0,
            listOf(ResistorColor.YELLOW, ResistorColor.VIOLET, ResistorColor.BROWN, ResistorColor.GOLD) to 470.0,
            listOf(ResistorColor.YELLOW, ResistorColor.VIOLET, ResistorColor.RED, ResistorColor.GOLD) to 4700.0,
        )
        cases.forEach { (bands, expected) ->
            assertEquals(expected, ResistorCalculatorEngine.calculate(BandCount.FOUR, bands).ohms, 0.000001)
        }
    }

    @Test fun convertsPersianAndArabicDigits() {
        assertEquals("4.700", ResistorCalculatorEngine.normalizeNumericInput("۴٫۷۰۰"))
        assertEquals("12.5", ResistorCalculatorEngine.normalizeNumericInput("١٢٫٥"))
        assertEquals("4.7", ResistorCalculatorEngine.normalizeNumericInput("4/7"))
    }

    @Test fun rejectsInvalidAndNonPositiveValues() {
        assertTrue(ResistorCalculatorEngine.convertToBands("", ResistanceUnit.OHM, BandCount.FOUR, ResistorColor.GOLD, brown) is ConversionResult.InvalidInput)
        assertTrue(ResistorCalculatorEngine.convertToBands("0", ResistanceUnit.OHM, BandCount.FOUR, ResistorColor.GOLD, brown) is ConversionResult.InvalidInput)
        assertTrue(ResistorCalculatorEngine.convertToBands("abc", ResistanceUnit.OHM, BandCount.FOUR, ResistorColor.GOLD, brown) is ConversionResult.InvalidInput)
    }

    @Test fun converts4700OhmsToFourAndFiveBandCodes() {
        val four = ResistorCalculatorEngine.convertToBands("4.7", ResistanceUnit.KILO_OHM, BandCount.FOUR, ResistorColor.GOLD, brown) as ConversionResult.Success
        val five = ResistorCalculatorEngine.convertToBands("4.7", ResistanceUnit.KILO_OHM, BandCount.FIVE, ResistorColor.GOLD, brown) as ConversionResult.Success
        assertEquals(4700.0, four.actualOhms, 0.000001)
        assertEquals(4700.0, five.actualOhms, 0.000001)
        assertEquals(4, four.bands.size)
        assertEquals(5, five.bands.size)
    }

    @Test fun flagsRoundedValues() {
        val result = ResistorCalculatorEngine.convertToBands("4.73", ResistanceUnit.KILO_OHM, BandCount.FOUR, ResistorColor.GOLD, brown) as ConversionResult.Success
        assertTrue(result.isRounded)
        assertFalse(result.actualOhms == result.requestedOhms)
    }

    @Test fun rejectsValuesOutsideSupportedMultiplierRange() {
        assertTrue(ResistorCalculatorEngine.convertToBands("0.001", ResistanceUnit.OHM, BandCount.FOUR, ResistorColor.GOLD, brown) is ConversionResult.OutOfRange)
    }
}
