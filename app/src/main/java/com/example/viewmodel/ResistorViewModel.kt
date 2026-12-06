package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ThemePreferences
import com.example.model.AppScreen
import com.example.model.BandCount
import com.example.model.CalculationResult
import com.example.model.ChartFilter
import com.example.model.ConversionResult
import com.example.model.QuickPreset
import com.example.model.ResistanceUnit
import com.example.model.ResistorCalculatorEngine
import com.example.model.ResistorColor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ResistorUiState(
    val currentScreen: AppScreen = AppScreen.DASHBOARD,
    val isDarkTheme: Boolean = false,
    // Calculator state
    val calcBandCount: BandCount = BandCount.FOUR,
    val calcBands: List<ResistorColor> = BandCount.FOUR.defaultBands(),
    val selectedBandIndex: Int = 0,
    val calcResult: CalculationResult = ResistorCalculatorEngine.calculate(
        BandCount.FOUR,
        BandCount.FOUR.defaultBands(),
    ),
    // Converter state
    val converterInput: String = "4.7",
    val converterUnit: ResistanceUnit = ResistanceUnit.KILO_OHM,
    val converterBandCount: BandCount = BandCount.FOUR,
    val converterTolerance: ResistorColor = ResistorColor.GOLD,
    val converterTempCo: ResistorColor = ResistorColor.BROWN,
    val conversionResult: ConversionResult = ResistorCalculatorEngine.convertToBands(
        rawInput = "4.7",
        unit = ResistanceUnit.KILO_OHM,
        bandCount = BandCount.FOUR,
        tolerance = ResistorColor.GOLD,
        tempCo = ResistorColor.BROWN,
    ),
    // Color chart filter
    val chartFilter: ChartFilter = ChartFilter.ALL,
)

class ResistorViewModel(application: Application) : AndroidViewModel(application) {

    private val themePreferences = ThemePreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(ResistorUiState())
    val uiState: StateFlow<ResistorUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            themePreferences.isDarkTheme.collect { isDark ->
                _uiState.update { it.copy(isDarkTheme = isDark) }
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun navigateBack() {
        _uiState.update { it.copy(currentScreen = AppScreen.DASHBOARD) }
    }

    fun toggleTheme() {
        val next = !_uiState.value.isDarkTheme
        _uiState.update { it.copy(isDarkTheme = next) }
        viewModelScope.launch {
            themePreferences.setDarkTheme(next)
        }
    }

    // --- Calculator Actions ---

    fun setCalcBandCount(bandCount: BandCount) {
        val current = _uiState.value
        if (current.calcBandCount == bandCount) return
        val newBands = adaptBands(current.calcBandCount, current.calcBands, bandCount)
        val newSelected = current.selectedBandIndex.coerceIn(0, bandCount.count - 1)
        _uiState.update {
            it.copy(
                calcBandCount = bandCount,
                calcBands = newBands,
                selectedBandIndex = newSelected,
                calcResult = ResistorCalculatorEngine.calculate(bandCount, newBands),
            )
        }
    }

    fun selectBand(index: Int) {
        val maxIndex = _uiState.value.calcBandCount.count - 1
        _uiState.update { it.copy(selectedBandIndex = index.coerceIn(0, maxIndex)) }
    }

    fun selectBandColor(color: ResistorColor) {
        _uiState.update { state ->
            val roles = state.calcBandCount.roles()
            val idx = state.selectedBandIndex.coerceIn(0, roles.lastIndex)
            if (color !in roles[idx].allowedColors()) return@update state
            val updated = state.calcBands.toMutableList().apply { this[idx] = color }
            state.copy(
                calcBands = updated,
                calcResult = ResistorCalculatorEngine.calculate(state.calcBandCount, updated),
            )
        }
    }

    fun resetCalculator() {
        _uiState.update { state ->
            val defaults = state.calcBandCount.defaultBands()
            state.copy(
                calcBands = defaults,
                selectedBandIndex = 0,
                calcResult = ResistorCalculatorEngine.calculate(state.calcBandCount, defaults),
            )
        }
    }

    // --- Converter Actions ---

    fun onConverterInputChange(raw: String) {
        val filtered = raw.filter { ch ->
            ch in '0'..'9' || ch in '۰'..'۹' || ch in '٠'..'٩' || ch == '.' || ch == '٫' || ch == ','
        }
        val dotCount = filtered.count { it == '.' || it == '٫' || it == ',' }
        if (dotCount > 1 || filtered.length > 12) return

        _uiState.update { state ->
            state.copy(
                converterInput = filtered,
                conversionResult = ResistorCalculatorEngine.convertToBands(
                    rawInput = filtered,
                    unit = state.converterUnit,
                    bandCount = state.converterBandCount,
                    tolerance = state.converterTolerance,
                    tempCo = state.converterTempCo,
                ),
            )
        }
    }

    fun setConverterUnit(unit: ResistanceUnit) {
        _uiState.update { state ->
            state.copy(
                converterUnit = unit,
                conversionResult = ResistorCalculatorEngine.convertToBands(
                    rawInput = state.converterInput,
                    unit = unit,
                    bandCount = state.converterBandCount,
                    tolerance = state.converterTolerance,
                    tempCo = state.converterTempCo,
                ),
            )
        }
    }

    fun setConverterBandCount(bandCount: BandCount) {
        _uiState.update { state ->
            state.copy(
                converterBandCount = bandCount,
                conversionResult = ResistorCalculatorEngine.convertToBands(
                    rawInput = state.converterInput,
                    unit = state.converterUnit,
                    bandCount = bandCount,
                    tolerance = state.converterTolerance,
                    tempCo = state.converterTempCo,
                ),
            )
        }
    }

    fun setConverterTolerance(color: ResistorColor) {
        if (color.tolerancePercent == null) return
        _uiState.update { state ->
            state.copy(
                converterTolerance = color,
                conversionResult = ResistorCalculatorEngine.convertToBands(
                    rawInput = state.converterInput,
                    unit = state.converterUnit,
                    bandCount = state.converterBandCount,
                    tolerance = color,
                    tempCo = state.converterTempCo,
                ),
            )
        }
    }

    fun setConverterTempCo(color: ResistorColor) {
        if (color.tempCoPpm == null) return
        _uiState.update { state ->
            state.copy(
                converterTempCo = color,
                conversionResult = ResistorCalculatorEngine.convertToBands(
                    rawInput = state.converterInput,
                    unit = state.converterUnit,
                    bandCount = state.converterBandCount,
                    tolerance = state.converterTolerance,
                    tempCo = color,
                ),
            )
        }
    }

    fun applyPreset(preset: QuickPreset) {
        _uiState.update { state ->
            state.copy(
                converterInput = preset.value,
                converterUnit = preset.unit,
                conversionResult = ResistorCalculatorEngine.convertToBands(
                    rawInput = preset.value,
                    unit = preset.unit,
                    bandCount = state.converterBandCount,
                    tolerance = state.converterTolerance,
                    tempCo = state.converterTempCo,
                ),
            )
        }
    }

    // --- Chart Filter ---

    fun setChartFilter(filter: ChartFilter) {
        _uiState.update { it.copy(chartFilter = filter) }
    }

    private fun adaptBands(
        from: BandCount,
        bands: List<ResistorColor>,
        to: BandCount,
    ): List<ResistorColor> {
        if (bands.size != from.count) return to.defaultBands()
        return when (from to to) {
            BandCount.FOUR to BandCount.FIVE -> listOf(
                bands[0],
                bands[1],
                ResistorColor.BLACK,
                bands[2],
                bands[3],
            )
            BandCount.FOUR to BandCount.SIX -> listOf(
                bands[0],
                bands[1],
                ResistorColor.BLACK,
                bands[2],
                bands[3],
                ResistorColor.BROWN,
            )
            BandCount.FIVE to BandCount.FOUR -> listOf(
                bands[0],
                bands[1],
                bands[3],
                bands[4],
            )
            BandCount.FIVE to BandCount.SIX -> bands + ResistorColor.BROWN
            BandCount.SIX to BandCount.FIVE -> bands.take(5)
            BandCount.SIX to BandCount.FOUR -> listOf(
                bands[0],
                bands[1],
                bands[3],
                bands[4],
            )
            else -> to.defaultBands()
        }
    }
}
