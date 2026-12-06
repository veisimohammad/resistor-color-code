package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.BandCount
import com.example.model.ResistorColor
import com.example.ui.theme.CeramicBeigeBase
import com.example.ui.theme.CeramicBeigeHighlight
import com.example.ui.theme.CeramicBeigeMid
import com.example.ui.theme.CeramicBeigeRim
import com.example.ui.theme.CeramicBeigeShadow
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.MetalLeadBase
import com.example.ui.theme.MetalLeadHighlight
import com.example.ui.theme.MetalLeadShadow
import com.example.ui.theme.ResistorAppTheme
import kotlin.math.abs

/**
 * Band normalized center positions [0f..1f] across the resistor ceramic body (left to right, IEC 60062).
 */
private fun bandPositionsFor(bandCount: BandCount): List<Pair<Float, Float>> = when (bandCount) {
    BandCount.FOUR -> listOf(
        0.18f to 0.082f, // Band 1 on left bulge transition
        0.37f to 0.075f, // Band 2
        0.53f to 0.075f, // Multiplier
        0.81f to 0.082f, // Tolerance (distinct gap on right)
    )
    BandCount.FIVE -> listOf(
        0.165f to 0.070f, // Band 1
        0.32f to 0.066f,  // Band 2
        0.45f to 0.066f,  // Band 3
        0.58f to 0.066f,  // Multiplier
        0.825f to 0.072f, // Tolerance
    )
    BandCount.SIX -> listOf(
        0.155f to 0.064f, // Band 1
        0.295f to 0.060f, // Band 2
        0.415f to 0.060f, // Band 3
        0.535f to 0.060f, // Multiplier
        0.705f to 0.060f, // Tolerance
        0.855f to 0.066f, // TempCo on right cap
    )
}

@Composable
fun RealisticResistor3DStage(
    bandCount: BandCount,
    bands: List<ResistorColor>,
    modifier: Modifier = Modifier,
    selectedBandIndex: Int? = null,
    onBandSelected: ((Int) -> Unit)? = null,
    subtitleHint: String? = null,
    isDimmed: Boolean = false,
) {
    val extended = ResistorAppTheme.extended
    val primaryColor = MaterialTheme.colorScheme.primary
    val cyanColor = extended.cyan
    val safeBands = if (bands.size == bandCount.count) bands else bandCount.defaultBands()

    // Animate each slot smoothly up to 6 bands
    val animatedBase = List(6) { idx ->
        val target = safeBands.getOrNull(idx)?.baseColor ?: Color.Transparent
        animateColorAsState(target, tween(260), label = "band_base_$idx").value
    }
    val animatedHighlight = List(6) { idx ->
        val target = safeBands.getOrNull(idx)?.highlightColor ?: Color.Transparent
        animateColorAsState(target, tween(260), label = "band_hi_$idx").value
    }
    val animatedShadow = List(6) { idx ->
        val target = safeBands.getOrNull(idx)?.shadowColor ?: Color.Transparent
        animateColorAsState(target, tween(260), label = "band_sh_$idx").value
    }

    val bandLayout = bandPositionsFor(bandCount)
    val stageShape = RoundedCornerShape(26.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(stageShape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(extended.resistorStageStart, extended.resistorStageEnd),
                ),
            )
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        extended.cardHighlight.copy(alpha = 0.65f),
                        extended.cardBorder,
                    ),
                ),
                shape = stageShape,
            )
            .padding(horizontal = 12.dp, vertical = 14.dp)
            .testTag("realistic_resistor_3d_stage"),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Subtle technical micro-header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(if (isDimmed) extended.subtleText else cyanColor),
                    )
                    Text(
                        text = stringResource(bandCount.labelRes),
                        style = MaterialTheme.typography.labelMedium,
                        color = extended.subtleText,
                    )
                }
                Text(
                    text = "IEC 60062",
                    fontFamily = JetBrainsMonoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = extended.subtleText.copy(alpha = 0.8f),
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Always render physical resistor left-to-right per IEC standard
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .let { base ->
                            if (onBandSelected != null) {
                                base.pointerInput(bandCount) {
                                    detectTapGestures { offset ->
                                        val bodyLeft = size.width * 0.145f
                                        val bodyWidth = size.width * 0.71f
                                        val normalizedX = (offset.x - bodyLeft) / bodyWidth
                                        if (normalizedX in -0.05f..1.05f) {
                                            val nearest = bandLayout.indices.minByOrNull { i ->
                                                abs(bandLayout[i].first - normalizedX)
                                            }
                                            if (nearest != null) {
                                                onBandSelected(nearest)
                                            }
                                        }
                                    }
                                }
                            } else {
                                base
                            }
                        },
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val centerY = h * 0.45f

                        // Ambient studio radial spotlight behind resistor
                        drawOval(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    primaryColor.copy(alpha = 0.14f),
                                    cyanColor.copy(alpha = 0.05f),
                                    Color.Transparent,
                                ),
                                center = Offset(w * 0.5f, centerY),
                                radius = w * 0.48f,
                            ),
                            topLeft = Offset(w * 0.06f, h * 0.02f),
                            size = Size(w * 0.88f, h * 0.86f),
                        )

                        // Soft realistic cast shadow underneath resistor
                        drawOval(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.34f),
                                    Color.Black.copy(alpha = 0.12f),
                                    Color.Transparent,
                                ),
                                center = Offset(w * 0.5f, centerY + h * 0.30f),
                                radius = w * 0.42f,
                            ),
                            topLeft = Offset(w * 0.11f, centerY + h * 0.21f),
                            size = Size(w * 0.78f, h * 0.20f),
                        )

                        // Lead wire geometry
                        val leadHeight = (h * 0.092f).coerceIn(9f, 22f)
                        val leadTop = centerY - leadHeight / 2f
                        val bodyLeft = w * 0.145f
                        val bodyRight = w * 0.855f
                        val bodyWidth = bodyRight - bodyLeft

                        val leadBrush = Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to MetalLeadShadow,
                                0.22f to MetalLeadHighlight,
                                0.42f to MetalLeadBase,
                                0.72f to MetalLeadShadow,
                                1.0f to MetalLeadBase.copy(alpha = 0.85f),
                            ),
                            startY = leadTop,
                            endY = leadTop + leadHeight,
                        )

                        // Left metallic lead
                        drawRoundRect(
                            brush = leadBrush,
                            topLeft = Offset(w * 0.015f, leadTop),
                            size = Size(bodyLeft - w * 0.015f + 8f, leadHeight),
                            cornerRadius = CornerRadius(leadHeight / 2f, leadHeight / 2f),
                        )

                        // Right metallic lead
                        drawRoundRect(
                            brush = leadBrush,
                            topLeft = Offset(bodyRight - 8f, leadTop),
                            size = Size(w * 0.985f - bodyRight + 8f, leadHeight),
                            cornerRadius = CornerRadius(leadHeight / 2f, leadHeight / 2f),
                        )

                        // Subtle contact occlusion where leads enter ceramic caps
                        drawRect(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.42f)),
                                startX = bodyLeft - 18f,
                                endX = bodyLeft + 2f,
                            ),
                            topLeft = Offset(bodyLeft - 18f, leadTop),
                            size = Size(20f, leadHeight),
                        )
                        drawRect(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Color.Black.copy(alpha = 0.42f), Color.Transparent),
                                startX = bodyRight - 2f,
                                endX = bodyRight + 18f,
                            ),
                            topLeft = Offset(bodyRight - 2f, leadTop),
                            size = Size(20f, leadHeight),
                        )

                        // Axial peanut/hourglass ceramic resistor body path
                        val capHalfH = h * 0.305f
                        val waistHalfH = h * 0.242f
                        val capCurveW = bodyWidth * 0.095f
                        val shoulderEnd = bodyWidth * 0.245f
                        val waistStart = bodyWidth * 0.31f

                        val bodyPath = Path().apply {
                            // Start left center edge
                            moveTo(bodyLeft, centerY)
                            // Left cap top curve
                            cubicTo(
                                bodyLeft,
                                centerY - capHalfH * 0.78f,
                                bodyLeft + capCurveW * 0.42f,
                                centerY - capHalfH,
                                bodyLeft + capCurveW * 1.15f,
                                centerY - capHalfH,
                            )
                            // Top left bulge shoulder into middle waist
                            cubicTo(
                                bodyLeft + shoulderEnd * 0.85f,
                                centerY - capHalfH,
                                bodyLeft + shoulderEnd,
                                centerY - waistHalfH,
                                bodyLeft + waistStart,
                                centerY - waistHalfH,
                            )
                            // Straight top barrel
                            lineTo(bodyRight - waistStart, centerY - waistHalfH)
                            // Top right waist into right bulge shoulder
                            cubicTo(
                                bodyRight - shoulderEnd,
                                centerY - waistHalfH,
                                bodyRight - shoulderEnd * 0.85f,
                                centerY - capHalfH,
                                bodyRight - capCurveW * 1.15f,
                                centerY - capHalfH,
                            )
                            // Right cap top curve to center
                            cubicTo(
                                bodyRight - capCurveW * 0.42f,
                                centerY - capHalfH,
                                bodyRight,
                                centerY - capHalfH * 0.78f,
                                bodyRight,
                                centerY,
                            )
                            // Right cap bottom curve
                            cubicTo(
                                bodyRight,
                                centerY + capHalfH * 0.78f,
                                bodyRight - capCurveW * 0.42f,
                                centerY + capHalfH,
                                bodyRight - capCurveW * 1.15f,
                                centerY + capHalfH,
                            )
                            // Bottom right bulge into waist
                            cubicTo(
                                bodyRight - shoulderEnd * 0.85f,
                                centerY + capHalfH,
                                bodyRight - shoulderEnd,
                                centerY + waistHalfH,
                                bodyRight - waistStart,
                                centerY + waistHalfH,
                            )
                            // Straight bottom barrel
                            lineTo(bodyLeft + waistStart, centerY + waistHalfH)
                            // Bottom left waist into bulge
                            cubicTo(
                                bodyLeft + shoulderEnd,
                                centerY + waistHalfH,
                                bodyLeft + shoulderEnd * 0.85f,
                                centerY + capHalfH,
                                bodyLeft + capCurveW * 1.15f,
                                centerY + capHalfH,
                            )
                            // Left cap bottom curve back to center
                            cubicTo(
                                bodyLeft + capCurveW * 0.42f,
                                centerY + capHalfH,
                                bodyLeft,
                                centerY + capHalfH * 0.78f,
                                bodyLeft,
                                centerY,
                            )
                            close()
                        }

                        val bodyTop = centerY - capHalfH
                        val bodyBottom = centerY + capHalfH
                        val bodyAlpha = if (isDimmed) 0.45f else 1f

                        // Clip inside realistic axial ceramic body
                        clipPath(bodyPath) {
                            // Vertical cylindrical ceramic shading
                            drawRect(
                                brush = Brush.verticalGradient(
                                    colorStops = arrayOf(
                                        0.0f to CeramicBeigeMid,
                                        0.16f to CeramicBeigeBase,
                                        0.28f to CeramicBeigeHighlight,
                                        0.48f to CeramicBeigeBase,
                                        0.74f to CeramicBeigeMid,
                                        0.92f to CeramicBeigeShadow,
                                        1.0f to CeramicBeigeRim,
                                    ),
                                    startY = bodyTop,
                                    endY = bodyBottom,
                                ),
                                topLeft = Offset(bodyLeft, bodyTop),
                                size = Size(bodyWidth, bodyBottom - bodyTop),
                                alpha = bodyAlpha,
                            )

                            // Subtle horizontal end-cap rounding vignette
                            drawRect(
                                brush = Brush.horizontalGradient(
                                    colorStops = arrayOf(
                                        0.0f to Color.Black.copy(alpha = 0.24f),
                                        0.10f to Color.Transparent,
                                        0.90f to Color.Transparent,
                                        1.0f to Color.Black.copy(alpha = 0.24f),
                                    ),
                                    startX = bodyLeft,
                                    endX = bodyRight,
                                ),
                                topLeft = Offset(bodyLeft, bodyTop),
                                size = Size(bodyWidth, bodyBottom - bodyTop),
                                alpha = bodyAlpha,
                            )

                            // Draw each accurate IEC color band with 3D cylindrical lighting
                            bandLayout.forEachIndexed { idx, (centerFrac, widthFrac) ->
                                val bw = bodyWidth * widthFrac
                                val bx = bodyLeft + bodyWidth * centerFrac - bw / 2f
                                val baseC = animatedBase[idx]
                                val hiC = animatedHighlight[idx]
                                val shC = animatedShadow[idx]
                                val isMetallic = safeBands.getOrNull(idx)?.isMetallic == true

                                val bandBrush = if (isMetallic) {
                                    Brush.verticalGradient(
                                        colorStops = arrayOf(
                                            0.0f to shC,
                                            0.18f to baseC,
                                            0.29f to hiC,
                                            0.42f to baseC,
                                            0.56f to hiC.copy(alpha = 0.85f),
                                            0.78f to shC,
                                            1.0f to shC.copy(alpha = 0.95f),
                                        ),
                                        startY = bodyTop,
                                        endY = bodyBottom,
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        colorStops = arrayOf(
                                            0.0f to shC,
                                            0.18f to baseC,
                                            0.30f to hiC,
                                            0.48f to baseC,
                                            0.78f to shC,
                                            1.0f to Color.Black.copy(alpha = 0.55f),
                                        ),
                                        startY = bodyTop,
                                        endY = bodyBottom,
                                    )
                                }

                                // Slight dark edge crispness for white/yellow bands
                                drawRect(
                                    color = Color.Black.copy(alpha = 0.16f),
                                    topLeft = Offset(bx - 1f, bodyTop),
                                    size = Size(bw + 2f, bodyBottom - bodyTop),
                                    alpha = bodyAlpha,
                                )

                                drawRect(
                                    brush = bandBrush,
                                    topLeft = Offset(bx, bodyTop),
                                    size = Size(bw, bodyBottom - bodyTop),
                                    alpha = bodyAlpha,
                                )
                            }

                            // Continuous glossy studio specular reflection ribbon across body & bands
                            drawRoundRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.White.copy(alpha = 0.42f),
                                        Color.White.copy(alpha = 0.10f),
                                        Color.Transparent,
                                    ),
                                    startY = centerY - waistHalfH * 0.72f,
                                    endY = centerY - waistHalfH * 0.08f,
                                ),
                                topLeft = Offset(bodyLeft + bodyWidth * 0.04f, centerY - waistHalfH * 0.68f),
                                size = Size(bodyWidth * 0.92f, waistHalfH * 0.56f),
                                cornerRadius = CornerRadius(18f, 18f),
                                alpha = bodyAlpha,
                            )

                            // Warm bounce light along the very bottom rim
                            drawRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.White.copy(alpha = 0.14f),
                                    ),
                                    startY = centerY + waistHalfH * 0.68f,
                                    endY = bodyBottom,
                                ),
                                topLeft = Offset(bodyLeft, centerY + waistHalfH * 0.68f),
                                size = Size(bodyWidth, bodyBottom - (centerY + waistHalfH * 0.68f)),
                                alpha = bodyAlpha,
                            )
                        }

                        // Subtle ceramic rim outline
                        drawPath(
                            path = bodyPath,
                            color = CeramicBeigeRim.copy(alpha = 0.42f * bodyAlpha),
                            style = Stroke(width = 1.6f),
                        )

                        // Active band selection indicator halo & pointer chevron
                        if (selectedBandIndex != null && selectedBandIndex in bandLayout.indices) {
                            val (centerFrac, widthFrac) = bandLayout[selectedBandIndex]
                            val cx = bodyLeft + bodyWidth * centerFrac
                            val bw = bodyWidth * widthFrac
                            val boxTop = centerY - capHalfH - 8f
                            val boxHeight = capHalfH * 2f + 16f

                            drawRoundRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(cyanColor, primaryColor),
                                ),
                                topLeft = Offset(cx - bw / 2f - 5f, boxTop),
                                size = Size(bw + 10f, boxHeight),
                                cornerRadius = CornerRadius(10f, 10f),
                                style = Stroke(width = 3.2f),
                            )

                            // Pointer triangle beneath active band
                            val tipY = boxTop + boxHeight + 4f
                            val pointer = Path().apply {
                                moveTo(cx, tipY)
                                lineTo(cx - 8f, tipY + 11f)
                                lineTo(cx + 8f, tipY + 11f)
                                close()
                            }
                            drawPath(pointer, color = cyanColor)
                        }

                        // Tiny numbered dot markers under every band for quick orientation
                        bandLayout.forEachIndexed { idx, (centerFrac, _) ->
                            val cx = bodyLeft + bodyWidth * centerFrac
                            val isSelected = selectedBandIndex == idx
                            val dotY = h * 0.90f
                            if (!isSelected) {
                                drawCircle(
                                    color = safeBands.getOrNull(idx)?.baseColor?.copy(alpha = 0.85f)
                                        ?: Color.Gray,
                                    radius = 4.2f,
                                    center = Offset(cx, dotY),
                                )
                            }
                        }
                    }
                }
            }

            if (subtitleHint != null) {
                Text(
                    text = subtitleHint,
                    style = MaterialTheme.typography.bodySmall,
                    color = extended.subtleText,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}
