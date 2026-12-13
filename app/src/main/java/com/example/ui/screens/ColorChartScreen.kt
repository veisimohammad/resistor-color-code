package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.ChartFilter
import com.example.model.ResistorColor
import com.example.ui.components.ElectronicsTopBar
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ResistorAppTheme

@Composable
fun ColorChartScreen(
    selectedFilter: ChartFilter,
    isDarkTheme: Boolean,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onToggleTheme: () -> Unit,
    onFilterChange: (ChartFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val extended = ResistorAppTheme.extended
    val filteredColors = remember(selectedFilter) {
        when (selectedFilter) {
            ChartFilter.ALL -> ResistorColor.entries.toList()
            ChartFilter.DIGITS -> ResistorColor.digitColors
            ChartFilter.TOLERANCE -> ResistorColor.toleranceColors
            ChartFilter.TEMP_CO -> ResistorColor.tempCoColors
        }
    }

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
                title = stringResource(R.string.card_chart_title),
                subtitle = stringResource(R.string.chart_subtitle),
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onBack = if (showBackButton) onBack else null,
            )

            // Interactive Filter Chips Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ChartFilter.entries.forEach { filter ->
                    val isSelected = filter == selectedFilter
                    Surface(
                        onClick = { onFilterChange(filter) },
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primary else extended.cardSurface,
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) MaterialTheme.colorScheme.primary else extended.cardBorder,
                        ),
                        modifier = Modifier.testTag("chart_filter_${filter.name.lowercase()}"),
                    ) {
                        Text(
                            text = stringResource(filter.labelRes),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .navigationBarsPadding(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp, top = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = filteredColors,
                    key = { it.name },
                ) { color ->
                    ResistorColorCard3D(color = color)
                }
            }
        }
    }
}

@Composable
private fun ResistorColorCard3D(
    color: ResistorColor,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val na = stringResource(R.string.label_not_applicable)
    val cardShape = RoundedCornerShape(22.dp)

    val cylinderBrush = if (color.isMetallic) {
        Brush.verticalGradient(
            colorStops = arrayOf(
                0.0f to color.shadowColor,
                0.22f to color.highlightColor,
                0.48f to color.baseColor,
                0.70f to color.highlightColor.copy(alpha = 0.85f),
                1.0f to color.shadowColor,
            ),
        )
    } else {
        Brush.verticalGradient(
            colorStops = arrayOf(
                0.0f to color.baseColor,
                0.26f to color.highlightColor,
                0.56f to color.baseColor,
                1.0f to color.shadowColor,
            ),
        )
    }

    val accentBorder = if (color == ResistorColor.BLACK) {
        extended.cardBorder
    } else {
        color.baseColor.copy(alpha = 0.45f)
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 7.dp,
                shape = cardShape,
                ambientColor = extended.shadowColor,
                spotColor = extended.shadowColor,
            )
            .clip(cardShape)
            .background(extended.cardSurface)
            .border(1.1.dp, accentBorder, cardShape)
            .padding(14.dp)
            .testTag("chart_card_${color.name.lowercase()}"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        // Large glossy 3D cylindrical color capsule with digit badge
        Box(
            modifier = Modifier
                .width(56.dp)
                .height(74.dp)
                .shadow(6.dp, RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
                .background(cylinderBrush)
                .border(
                    width = 1.dp,
                    color = if (color == ResistorColor.WHITE) {
                        Color.Gray.copy(alpha = 0.45f)
                    } else {
                        Color.White.copy(alpha = 0.25f)
                    },
                    shape = RoundedCornerShape(16.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = color.digit?.toString() ?: if (color == ResistorColor.GOLD) "Au" else "Ag",
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = if (color.needsDarkText) DeepNavy else Color.White,
            )
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Color Name (Persian + English)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(color.nameRes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = color.englishName,
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = extended.subtleText,
                )
            }

            // 4 Spec Mini-Badges (Digit, Multiplier, Tolerance, TempCo)
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    SpecMiniCell(
                        label = stringResource(R.string.chart_col_digit),
                        value = color.digit?.toString() ?: na,
                        isActive = color.digit != null,
                        modifier = Modifier.weight(0.7f),
                    )
                    SpecMiniCell(
                        label = stringResource(R.string.chart_col_multiplier),
                        value = color.multiplierLabel.replace(" Ω", "Ω").replace(" ", ""),
                        isActive = true,
                        modifier = Modifier.weight(1.1f),
                    )
                    SpecMiniCell(
                        label = stringResource(R.string.chart_col_tolerance),
                        value = color.toleranceLabel ?: na,
                        isActive = color.toleranceLabel != null,
                        modifier = Modifier.weight(0.95f),
                    )
                    SpecMiniCell(
                        label = stringResource(R.string.chart_col_tempco),
                        value = color.tempCoPpm?.let { "${it}ppm" } ?: na,
                        isActive = color.tempCoPpm != null,
                        modifier = Modifier.weight(0.95f),
                    )
                }
            }
        }
    }
}

@Composable
private fun SpecMiniCell(
    label: String,
    value: String,
    isActive: Boolean,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val shape = RoundedCornerShape(10.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(extended.cardSurfaceAlt)
            .padding(horizontal = 4.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontSize = 11.5.sp,
            color = extended.subtleText,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal,
            fontSize = 13.sp,
            color = if (isActive) MaterialTheme.colorScheme.onSurface
            else extended.subtleText.copy(alpha = 0.5f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}
