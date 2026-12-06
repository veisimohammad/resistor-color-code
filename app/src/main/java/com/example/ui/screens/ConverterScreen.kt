package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.BandCount
import com.example.model.ConversionResult
import com.example.model.QuickPreset
import com.example.model.ResistanceUnit
import com.example.model.ResistorCalculatorEngine
import com.example.model.ResistorColor
import com.example.ui.components.BandCountSelector
import com.example.ui.components.ColorCylinderSwatch3D
import com.example.ui.components.ElectronicsTopBar
import com.example.ui.components.MetricReadoutTile
import com.example.ui.components.PremiumGlassCard
import com.example.ui.components.RealisticResistor3DStage
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ResistorAppTheme

@Composable
fun ConverterScreen(
    inputValue: String,
    unit: ResistanceUnit,
    bandCount: BandCount,
    tolerance: ResistorColor,
    tempCo: ResistorColor,
    conversionResult: ConversionResult,
    isDarkTheme: Boolean,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onToggleTheme: () -> Unit,
    onInputChange: (String) -> Unit,
    onUnitChange: (ResistanceUnit) -> Unit,
    onBandCountChange: (BandCount) -> Unit,
    onToleranceChange: (ResistorColor) -> Unit,
    onTempCoChange: (ResistorColor) -> Unit,
    onPresetClick: (QuickPreset) -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val extended = ResistorAppTheme.extended
    val success = conversionResult as? ConversionResult.Success
    val displayBands = success?.bands ?: bandCount.defaultBands()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
        ) {
            ElectronicsTopBar(
                title = stringResource(R.string.card_converter_title),
                subtitle = stringResource(R.string.app_standard_badge),
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onBack = if (showBackButton) onBack else null,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                BandCountSelector(
                    selected = bandCount,
                    onSelect = onBandCountChange,
                    testTagPrefix = "conv_band_count",
                )

                // Live 3D Resistor Preview
                RealisticResistor3DStage(
                    bandCount = bandCount,
                    bands = displayBands,
                    isDimmed = success == null,
                )

                // Value & Unit Input Card
                PremiumGlassCard(
                    accentColor = extended.purple,
                    contentPadding = 16.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.converter_input_label),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = inputValue,
                        onValueChange = onInputChange,
                        singleLine = true,
                        placeholder = {
                            Text(
                                text = stringResource(R.string.converter_input_placeholder),
                                style = MaterialTheme.typography.bodyMedium,
                                color = extended.subtleText,
                            )
                        },
                        textStyle = TextStyle(
                            fontFamily = JetBrainsMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Start,
                        ),
                        trailingIcon = {
                            if (inputValue.isNotEmpty()) {
                                IconButton(
                                    onClick = { onInputChange("") },
                                    modifier = Modifier.testTag("conv_clear_input"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = stringResource(R.string.cd_reset),
                                        tint = extended.subtleText,
                                    )
                                }
                            }
                        },
                        suffix = {
                            Text(
                                text = stringResource(unit.shortRes),
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = extended.purple,
                            )
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = extended.purple,
                            unfocusedBorderColor = extended.cardBorder,
                            focusedContainerColor = extended.cardSurfaceAlt,
                            unfocusedContainerColor = extended.cardSurfaceAlt,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("converter_value_input"),
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Unit Selector (Ohms / kOhms / MOhms)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ResistanceUnit.entries.forEach { option ->
                            val isSelected = option == unit
                            Surface(
                                onClick = { onUnitChange(option) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) extended.purple else extended.cardSurfaceAlt,
                                border = BorderStroke(
                                    1.dp,
                                    if (isSelected) extended.purple else extended.cardBorder,
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("conv_unit_${option.name.lowercase()}"),
                            ) {
                                Text(
                                    text = stringResource(option.labelRes),
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(vertical = 11.dp, horizontal = 4.dp),
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Common Quick Preset Chips
                    Text(
                        text = stringResource(R.string.converter_presets_label),
                        style = MaterialTheme.typography.labelMedium,
                        color = extended.subtleText,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            ResistorCalculatorEngine.commonPresets.forEach { preset ->
                                val active = inputValue == preset.value && unit == preset.unit
                                Surface(
                                    onClick = { onPresetClick(preset) },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (active) {
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)
                                    } else {
                                        extended.cardSurfaceAlt
                                    },
                                    border = BorderStroke(
                                        1.dp,
                                        if (active) MaterialTheme.colorScheme.primary else extended.cardBorder,
                                    ),
                                ) {
                                    Text(
                                        text = preset.label,
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (active) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                // Error or Rounded Notice Banner
                when (conversionResult) {
                    ConversionResult.InvalidInput -> {
                        if (inputValue.isNotBlank()) {
                            StatusBanner(
                                text = stringResource(R.string.converter_error_invalid),
                                isError = true,
                            )
                        }
                    }
                    ConversionResult.OutOfRange -> {
                        StatusBanner(
                            text = stringResource(R.string.converter_error_range),
                            isError = true,
                        )
                    }
                    is ConversionResult.Success -> {
                        if (conversionResult.isRounded) {
                            StatusBanner(
                                text = stringResource(
                                    R.string.converter_rounded_note,
                                    conversionResult.calculation.smartDisplay,
                                ),
                                isError = false,
                            )
                        }
                    }
                }

                // Tolerance & optional TempCo Pickers
                PremiumGlassCard(
                    accentColor = extended.gold,
                    contentPadding = 14.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.converter_tolerance_label),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ResistorColor.toleranceColors.forEach { color ->
                            val selected = color == tolerance
                            CompactColorOptionChip(
                                color = color,
                                valueText = color.toleranceLabel.orEmpty(),
                                selected = selected,
                                onClick = { onToleranceChange(color) },
                                tag = "conv_tol_${color.name.lowercase()}",
                            )
                        }
                    }

                    if (bandCount == BandCount.SIX) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = stringResource(R.string.converter_tempco_label),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            ResistorColor.tempCoColors.forEach { color ->
                                val selected = color == tempCo
                                CompactColorOptionChip(
                                    color = color,
                                    valueText = "${color.tempCoPpm} ppm",
                                    selected = selected,
                                    onClick = { onTempCoChange(color) },
                                    tag = "conv_ppm_${color.name.lowercase()}",
                                )
                            }
                        }
                    }
                }

                // Resulting Color Band Breakdown
                if (success != null) {
                    val roles = bandCount.roles()
                    PremiumGlassCard(
                        accentColor = extended.cyan,
                        contentPadding = 16.dp,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = stringResource(R.string.converter_result_bands),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            success.bands.forEachIndexed { idx, color ->
                                val role = roles[idx]
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(extended.cardSurfaceAlt)
                                        .border(1.dp, extended.cardBorder, RoundedCornerShape(14.dp))
                                        .padding(horizontal = 12.dp, vertical = 9.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        ColorCylinderSwatch3D(
                                            color = color,
                                            width = 34.dp,
                                            height = 22.dp,
                                            cornerRadius = 7.dp,
                                        )
                                        Column {
                                            Text(
                                                text = stringResource(color.nameRes),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.onSurface,
                                            )
                                            Text(
                                                text = "${idx + 1}. ${stringResource(role.labelRes)}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = extended.subtleText,
                                            )
                                        }
                                    }

                                    Text(
                                        text = role.badgeValue(color),
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = extended.cyan,
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                MetricReadoutTile(
                                    label = stringResource(R.string.label_ohms),
                                    value = success.calculation.ohmsDisplay,
                                    accentColor = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.weight(1f),
                                )
                                MetricReadoutTile(
                                    label = stringResource(R.string.label_kilohms),
                                    value = success.calculation.kilohmsDisplay,
                                    accentColor = extended.cyan,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompactColorOptionChip(
    color: ResistorColor,
    valueText: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String,
) {
    val extended = ResistorAppTheme.extended
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .clip(shape)
            .background(
                if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                else extended.cardSurfaceAlt,
            )
            .border(
                width = if (selected) 1.8.dp else 1.dp,
                color = if (selected) extended.cyan else extended.cardBorder,
                shape = shape,
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 9.dp)
            .testTag(tag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(7.dp),
    ) {
        ColorCylinderSwatch3D(
            color = color,
            width = 20.dp,
            height = 20.dp,
            cornerRadius = 10.dp,
        )
        Column {
            Text(
                text = valueText,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = stringResource(color.nameRes),
                style = MaterialTheme.typography.labelSmall,
                color = extended.subtleText,
            )
        }
    }
}

@Composable
private fun StatusBanner(
    text: String,
    isError: Boolean,
) {
    val extended = ResistorAppTheme.extended
    val tint = if (isError) MaterialTheme.colorScheme.error else extended.gold
    val shape = RoundedCornerShape(14.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(tint.copy(alpha = 0.12f))
            .border(1.dp, tint.copy(alpha = 0.45f), shape)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = if (isError) Icons.Rounded.ErrorOutline else Icons.Rounded.Info,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(18.dp),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}
