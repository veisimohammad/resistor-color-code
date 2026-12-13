package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.BandCount
import com.example.model.BandRole
import com.example.model.CalculationResult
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
fun CalculatorScreen(
    bandCount: BandCount,
    bands: List<ResistorColor>,
    selectedBandIndex: Int,
    result: CalculationResult,
    isDarkTheme: Boolean,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onToggleTheme: () -> Unit,
    onBandCountChange: (BandCount) -> Unit,
    onSelectBand: (Int) -> Unit,
    onSelectColor: (ResistorColor) -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    val extended = ResistorAppTheme.extended
    val roles = bandCount.roles()
    val safeIndex = selectedBandIndex.coerceIn(0, roles.lastIndex)
    val activeRole = roles[safeIndex]
    val activeColor = bands.getOrElse(safeIndex) { ResistorColor.BROWN }
    val allowedColors = activeRole.allowedColors()
    val copiedMsg = stringResource(R.string.action_copied)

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
                title = stringResource(R.string.card_calculator_title),
                subtitle = stringResource(R.string.app_standard_badge),
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onBack = if (showBackButton) onBack else null,
                trailingAction = {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = extended.cardSurface,
                        border = BorderStroke(1.dp, extended.cardBorder),
                        shadowElevation = 2.dp,
                    ) {
                        IconButton(
                            onClick = onReset,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("calc_reset_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = stringResource(R.string.cd_reset),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                },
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
                // 4 / 5 / 6 Band Count Selector
                BandCountSelector(
                    selected = bandCount,
                    onSelect = onBandCountChange,
                    testTagPrefix = "calc_band_count",
                )

                // Large Realistic 3D Resistor Visualization (Interactive)
                RealisticResistor3DStage(
                    bandCount = bandCount,
                    bands = bands,
                    selectedBandIndex = safeIndex,
                    onBandSelected = onSelectBand,
                    subtitleHint = stringResource(R.string.label_select_band_hint),
                )

                // Primary Calculation Results Card
                PremiumGlassCard(
                    accentColor = MaterialTheme.colorScheme.primary,
                    contentPadding = 16.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.result_title),
                            style = MaterialTheme.typography.labelLarge,
                            color = extended.subtleText,
                        )
                        Surface(
                            onClick = {
                                val summary = buildString {
                                    append(result.smartDisplay)
                                    append(" ")
                                    append(result.toleranceLabel)
                                    result.tempCoLabel?.let { append(" ($it)") }
                                }
                                copyToClipboard(context, summary)
                                Toast.makeText(context, copiedMsg, Toast.LENGTH_SHORT).show()
                            },
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            modifier = Modifier.testTag("calc_copy_button"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ContentCopy,
                                    contentDescription = stringResource(R.string.cd_copy_result),
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(15.dp),
                                )
                                Text(
                                    text = result.toleranceLabel,
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Big precision value display (always LTR so "4.7 kΩ" renders cleanly)
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.Bottom,
                        ) {
                            Text(
                                text = result.smartDisplay,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 40.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.testTag("calc_result_value"),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Ω / kΩ / MΩ Breakdown Row
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            MetricReadoutTile(
                                label = stringResource(R.string.label_ohms),
                                value = result.ohmsDisplay,
                                accentColor = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(1f),
                            )
                            MetricReadoutTile(
                                label = stringResource(R.string.label_kilohms),
                                value = result.kilohmsDisplay,
                                accentColor = extended.cyan,
                                modifier = Modifier.weight(1f),
                            )
                            MetricReadoutTile(
                                label = stringResource(R.string.label_megohms),
                                value = result.megohmsDisplay,
                                accentColor = extended.purple,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Tolerance + Range + optional TempCo (PPM)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        MetricReadoutTile(
                            label = stringResource(R.string.label_tolerance),
                            value = result.toleranceLabel,
                            accentColor = extended.gold,
                            modifier = Modifier.weight(0.85f),
                        )
                        if (result.tempCoLabel != null) {
                            MetricReadoutTile(
                                label = stringResource(R.string.label_tempco),
                                value = result.tempCoLabel,
                                accentColor = extended.emerald,
                                modifier = Modifier.weight(1.15f),
                            )
                        } else {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                MetricReadoutTile(
                                    label = stringResource(R.string.label_range),
                                    value = result.rangeDisplay,
                                    accentColor = extended.emerald,
                                    modifier = Modifier.weight(1.45f),
                                )
                            }
                        }
                    }

                    if (result.tempCoLabel != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            MetricReadoutTile(
                                label = stringResource(R.string.label_range),
                                value = result.rangeDisplay,
                                accentColor = extended.cyan,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }

                // Band Selector Pills (ordered 1..N LTR visually or clean horizontal scroll)
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        roles.forEachIndexed { index, role ->
                            val bandColor = bands.getOrElse(index) { ResistorColor.BROWN }
                            val isSelected = index == safeIndex
                            BandTabPill(
                                index = index + 1,
                                role = role,
                                color = bandColor,
                                isSelected = isSelected,
                                onClick = { onSelectBand(index) },
                            )
                        }
                    }
                }

                // Active Band Color Picker Card
                PremiumGlassCard(
                    accentColor = extended.cyan,
                    contentPadding = 14.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(
                                R.string.label_active_band,
                                stringResource(activeRole.labelRes),
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            ColorCylinderSwatch3D(
                                color = activeColor,
                                width = 26.dp,
                                height = 16.dp,
                                cornerRadius = 6.dp,
                            )
                            Text(
                                text = stringResource(activeColor.nameRes),
                                style = MaterialTheme.typography.labelMedium,
                                color = extended.cyan,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // 3-column grid of valid 3D glossy color buttons
                    val rows = allowedColors.chunked(3)
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        rows.forEach { rowColors ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                rowColors.forEach { color ->
                                    ColorPickerButton3D(
                                        color = color,
                                        badgeText = activeRole.badgeValue(color),
                                        isSelected = color == activeColor,
                                        onClick = { onSelectColor(color) },
                                        modifier = Modifier.weight(1f),
                                    )
                                }
                                repeat(3 - rowColors.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BandTabPill(
    index: Int,
    role: BandRole,
    color: ResistorColor,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val extended = ResistorAppTheme.extended
    val shape = RoundedCornerShape(16.dp)
    val borderColor = if (isSelected) extended.cyan else extended.cardBorder
    val bgColor = if (isSelected) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
    } else {
        extended.cardSurface
    }

    Column(
        modifier = Modifier
            .clip(shape)
            .background(bgColor)
            .border(width = if (isSelected) 1.8.dp else 1.dp, color = borderColor, shape = shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 9.dp)
            .testTag("band_tab_$index"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) extended.cyan else extended.cyan.copy(alpha = 0.18f),
                    )
                    .border(
                        width = 1.dp,
                        color = if (isSelected) extended.cyan else extended.cyan.copy(alpha = 0.45f),
                        shape = CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = index.toString(),
                    fontFamily = JetBrainsMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    lineHeight = 16.sp,
                    textAlign = TextAlign.Center,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.onSecondary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                )
            }
            ColorCylinderSwatch3D(
                color = color,
                width = 24.dp,
                height = 14.dp,
                cornerRadius = 5.dp,
            )
        }
        Text(
            text = stringResource(role.labelRes),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) MaterialTheme.colorScheme.onSurface else extended.subtleText,
            maxLines = 1,
        )
    }
}

@Composable
private fun ColorPickerButton3D(
    color: ResistorColor,
    badgeText: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val shape = RoundedCornerShape(14.dp)

    Column(
        modifier = modifier
            .clip(shape)
            .background(
                if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                else extended.cardSurfaceAlt,
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) extended.cyan else extended.cardBorder,
                shape = shape,
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 9.dp)
            .testTag("color_pick_${color.name.lowercase()}"),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            ColorCylinderSwatch3D(
                color = color,
                width = 58.dp,
                height = 24.dp,
                cornerRadius = 8.dp,
            )
            if (isSelected) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = if (color.needsDarkText) Color.Black else Color.White,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
        Text(
            text = stringResource(color.nameRes),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Text(
            text = badgeText,
            fontFamily = JetBrainsMonoFontFamily,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) extended.cyan else extended.subtleText,
            maxLines = 1,
        )
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText("Resistance", text))
}
