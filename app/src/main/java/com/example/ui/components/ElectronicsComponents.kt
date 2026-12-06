package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.BandCount
import com.example.model.ResistorColor
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.ResistorAppTheme

/**
 * Subtle decorative PCB circuit trace lines drawn softly in the background.
 */
@Composable
fun CircuitTraceBackground(modifier: Modifier = Modifier) {
    val extended = ResistorAppTheme.extended
    val traceColor = extended.circuitTrace
    val glowPrimary = extended.ambientGlowPrimary
    val glowSecondary = extended.ambientGlowSecondary

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val stroke = Stroke(width = 1.6f, cap = StrokeCap.Round)

        // Soft modern aurora ambient glows
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(glowPrimary, Color.Transparent),
                center = Offset(w * 0.85f, h * 0.08f),
                radius = w * 0.72f,
            ),
            radius = w * 0.72f,
            center = Offset(w * 0.85f, h * 0.08f),
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(glowSecondary, Color.Transparent),
                center = Offset(w * 0.12f, h * 0.52f),
                radius = w * 0.65f,
            ),
            radius = w * 0.65f,
            center = Offset(w * 0.12f, h * 0.52f),
        )

        // Top-right trace cluster
        val p1 = Path().apply {
            moveTo(w * 0.68f, 0f)
            lineTo(w * 0.68f, h * 0.08f)
            lineTo(w * 0.80f, h * 0.14f)
            lineTo(w * 0.80f, h * 0.22f)
        }
        drawPath(p1, color = traceColor, style = stroke)
        drawCircle(traceColor, radius = 4.5f, center = Offset(w * 0.80f, h * 0.22f))

        val p2 = Path().apply {
            moveTo(w * 0.86f, 0f)
            lineTo(w * 0.86f, h * 0.11f)
            lineTo(w * 0.94f, h * 0.16f)
        }
        drawPath(p2, color = traceColor, style = stroke)
        drawCircle(traceColor, radius = 4f, center = Offset(w * 0.94f, h * 0.16f))

        // Mid-left trace
        val p3 = Path().apply {
            moveTo(0f, h * 0.42f)
            lineTo(w * 0.12f, h * 0.42f)
            lineTo(w * 0.20f, h * 0.48f)
            lineTo(w * 0.20f, h * 0.57f)
        }
        drawPath(p3, color = traceColor, style = stroke)
        drawCircle(traceColor, radius = 4.5f, center = Offset(w * 0.20f, h * 0.57f))

        // Bottom-right subtle trace
        val p4 = Path().apply {
            moveTo(w, h * 0.78f)
            lineTo(w * 0.84f, h * 0.78f)
            lineTo(w * 0.76f, h * 0.84f)
            lineTo(w * 0.76f, h * 0.92f)
        }
        drawPath(p4, color = traceColor, style = stroke)
        drawCircle(traceColor, radius = 4.5f, center = Offset(w * 0.76f, h * 0.92f))
    }
}

@Composable
fun ElectronicsTopBar(
    title: String,
    subtitle: String? = null,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onBack: (() -> Unit)? = null,
    trailingAction: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (onBack != null) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = extended.cardSurface,
                border = BorderStroke(1.dp, extended.cardBorder),
                shadowElevation = 2.dp,
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("top_bar_back_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back),
                        tint = MaterialTheme.colorScheme.onSurface,
                    )
                }
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = extended.subtleText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        if (trailingAction != null) {
            trailingAction()
        }

        ThemeTogglePill(
            isDarkTheme = isDarkTheme,
            onToggle = onToggleTheme,
        )
    }
}

@Composable
fun ThemeTogglePill(
    isDarkTheme: Boolean,
    onToggle: () -> Unit,
    showLabel: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val iconTint = if (isDarkTheme) extended.gold else MaterialTheme.colorScheme.primary
    Surface(
        onClick = onToggle,
        shape = RoundedCornerShape(14.dp),
        color = extended.cardSurface,
        border = BorderStroke(1.dp, extended.cardBorder),
        shadowElevation = 2.dp,
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("theme_toggle_button"),
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = if (showLabel) 12.dp else 11.dp,
                vertical = 11.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                contentDescription = stringResource(R.string.cd_toggle_theme),
                tint = iconTint,
                modifier = Modifier.size(22.dp),
            )
            if (showLabel) {
                Text(
                    text = stringResource(if (isDarkTheme) R.string.theme_light else R.string.theme_dark),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        }
    }
}

@Composable
fun BandCountSelector(
    selected: BandCount,
    onSelect: (BandCount) -> Unit,
    modifier: Modifier = Modifier,
    testTagPrefix: String = "band_count",
) {
    val extended = ResistorAppTheme.extended
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = extended.cardSurfaceAlt,
        border = BorderStroke(1.dp, extended.cardBorder),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            BandCount.entries.forEach { option ->
                val isSelected = option == selected
                val bgColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                    animationSpec = tween(220),
                    label = "band_tab_bg",
                )
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.onPrimary else extended.subtleText,
                    animationSpec = tween(220),
                    label = "band_tab_fg",
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .background(bgColor)
                        .clickable { onSelect(option) }
                        .padding(vertical = 12.dp)
                        .testTag("${testTagPrefix}_${option.count}"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = stringResource(option.labelRes),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = contentColor,
                    )
                }
            }
        }
    }
}

@Composable
fun PremiumGlassCard(
    modifier: Modifier = Modifier,
    accentColor: Color? = null,
    cornerRadius: Dp = 22.dp,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val extended = ResistorAppTheme.extended
    val shape = RoundedCornerShape(cornerRadius)
    val borderBrush = if (accentColor != null) {
        Brush.verticalGradient(
            listOf(accentColor.copy(alpha = 0.50f), extended.cardBorder),
        )
    } else {
        Brush.verticalGradient(
            listOf(extended.cardHighlight.copy(alpha = 0.55f), extended.cardBorder),
        )
    }

    Column(
        modifier = modifier
            .shadow(
                elevation = 8.dp,
                shape = shape,
                ambientColor = extended.shadowColor,
                spotColor = extended.shadowColor,
            )
            .clip(shape)
            .background(extended.cardSurface)
            .border(width = 1.dp, brush = borderBrush, shape = shape)
            .padding(contentPadding),
        content = content,
    )
}

@Composable
fun MetricReadoutTile(
    label: String,
    value: String,
    accentColor: Color,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val shape = RoundedCornerShape(16.dp)
    Column(
        modifier = modifier
            .clip(shape)
            .background(extended.cardSurfaceAlt)
            .border(1.dp, accentColor.copy(alpha = 0.28f), shape)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .clip(CircleShape)
                    .background(accentColor),
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = extended.subtleText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            fontFamily = JetBrainsMonoFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurface,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Realistic 3D cylindrical glossy color swatch representing an IEC 60062 band.
 */
@Composable
fun ColorCylinderSwatch3D(
    color: ResistorColor,
    width: Dp = 36.dp,
    height: Dp = 26.dp,
    cornerRadius: Dp = 10.dp,
    modifier: Modifier = Modifier,
) {
    val brush = if (color.isMetallic) {
        Brush.verticalGradient(
            colorStops = arrayOf(
                0.0f to color.shadowColor,
                0.22f to color.highlightColor,
                0.48f to color.baseColor,
                0.68f to color.highlightColor.copy(alpha = 0.85f),
                1.0f to color.shadowColor,
            ),
        )
    } else {
        Brush.verticalGradient(
            colorStops = arrayOf(
                0.0f to color.baseColor,
                0.28f to color.highlightColor,
                0.55f to color.baseColor,
                1.0f to color.shadowColor,
            ),
        )
    }
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .width(width)
            .height(height)
            .clip(shape)
            .background(brush)
            .border(
                width = 1.dp,
                color = if (color == ResistorColor.WHITE) {
                    Color.Gray.copy(alpha = 0.45f)
                } else {
                    Color.White.copy(alpha = 0.22f)
                },
                shape = shape,
            ),
    )
}
