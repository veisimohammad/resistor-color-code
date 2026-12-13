package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.TableChart
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.ElectronicsTopBar
import com.example.ui.components.PremiumGlassCard
import com.example.ui.theme.BandGoldBase
import com.example.ui.theme.BandRedBase
import com.example.ui.theme.BandVioletBase
import com.example.ui.theme.BandYellowBase
import com.example.ui.theme.BrightCyan
import com.example.ui.theme.DarkSlate
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectronicPurple
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.IceWhite
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LightGray
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.ResistorAppTheme

private data class BrandSwatch(
    val name: String,
    val color: Color,
) {
    val hex: String get() = "#%06X".format(color.toArgb() and 0xFFFFFF)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AboutScreen(
    isDarkTheme: Boolean,
    showBackButton: Boolean,
    onBack: () -> Unit,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val extended = ResistorAppTheme.extended
    var showBrandGuide by remember { mutableStateOf(false) }

    val brandSwatches = remember {
        listOf(
            BrandSwatch("Electric Blue", ElectricBlue),
            BrandSwatch("Bright Cyan", BrightCyan),
            BrandSwatch("Metallic Gold", MetallicGold),
            BrandSwatch("Ice White", IceWhite),
            BrandSwatch("Electronic Purple", ElectronicPurple),
            BrandSwatch("Emerald Green", EmeraldGreen),
            BrandSwatch("Deep Navy", DeepNavy),
            BrandSwatch("Light Gray", LightGray),
            BrandSwatch("Dark Slate", DarkSlate),
        )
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
                title = stringResource(R.string.card_about_title),
                subtitle = stringResource(R.string.app_name),
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme,
                onBack = if (showBackButton) onBack else null,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // ---- Hero: developer profile + key facts ----
                val profileShape = RoundedCornerShape(28.dp)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(
                            elevation = 16.dp,
                            shape = profileShape,
                            ambientColor = MetallicGold.copy(alpha = 0.2f),
                            spotColor = extended.shadowColor,
                        )
                        .clip(profileShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    extended.heroGradientStart,
                                    extended.heroGradientMid,
                                    extended.heroGradientEnd,
                                ),
                            ),
                        )
                        .border(
                            width = 1.4.dp,
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.55f),
                                    MetallicGold.copy(alpha = 0.72f),
                                    BrightCyan.copy(alpha = 0.55f),
                                ),
                            ),
                            shape = profileShape,
                        )
                        .padding(horizontal = 20.dp, vertical = 26.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(124.dp)
                            .shadow(14.dp, CircleShape)
                            .clip(CircleShape)
                            .background(DeepNavy)
                            .border(
                                width = 2.5.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(MetallicGold, BrightCyan, MetallicGold),
                                ),
                                shape = CircleShape,
                            ),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_icon_developer_1796584732237),
                            contentDescription = stringResource(R.string.about_name),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }

                    Text(
                        text = stringResource(R.string.about_name),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = IceWhite,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.testTag("about_developer_name"),
                    )
                    Text(
                        text = stringResource(R.string.about_role),
                        style = MaterialTheme.typography.bodyMedium,
                        color = IceWhite.copy(alpha = 0.85f),
                        textAlign = TextAlign.Center,
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        DegreeChip(
                            icon = Icons.Rounded.Memory,
                            text = stringResource(R.string.about_degree_1),
                            accent = MetallicGold,
                        )
                        DegreeChip(
                            icon = Icons.Rounded.Code,
                            text = stringResource(R.string.about_degree_2),
                            accent = BrightCyan,
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color.White.copy(alpha = 0.10f))
                            .padding(vertical = 12.dp, horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        HeroStat(
                            value = stringResource(R.string.about_stat_colors_value),
                            label = stringResource(R.string.about_stat_colors_label),
                            modifier = Modifier.weight(1f),
                        )
                        HeroStat(
                            value = stringResource(R.string.about_stat_types_value),
                            label = stringResource(R.string.about_stat_types_label),
                            modifier = Modifier.weight(1f),
                        )
                        HeroStat(
                            value = stringResource(R.string.about_stat_offline_value),
                            label = stringResource(R.string.about_stat_offline_label),
                            modifier = Modifier.weight(1f),
                        )
                    }
                }

                // ---- About the app ----
                PremiumGlassCard(
                    accentColor = extended.cyan,
                    cornerRadius = 24.dp,
                    contentPadding = 20.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    SectionTitle(stringResource(R.string.about_section_app), extended.cyan)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.about_app_intro),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = extended.cardBorder)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = stringResource(R.string.about_description),
                        style = MaterialTheme.typography.bodyMedium,
                        color = extended.subtleText,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("about_description_text"),
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        AudienceChip(stringResource(R.string.about_audience_students), extended.cyan)
                        AudienceChip(stringResource(R.string.about_audience_learners), MaterialTheme.colorScheme.primary)
                        AudienceChip(stringResource(R.string.about_audience_repair), extended.gold)
                        AudienceChip(stringResource(R.string.about_audience_hobbyists), extended.purple)
                    }
                }

                // ---- Features ----
                PremiumGlassCard(
                    accentColor = MaterialTheme.colorScheme.primary,
                    cornerRadius = 24.dp,
                    contentPadding = 20.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    SectionTitle(stringResource(R.string.about_section_features), MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        FeatureRow(
                            icon = Icons.Rounded.Calculate,
                            title = stringResource(R.string.about_feat_calc_title),
                            description = stringResource(R.string.about_feat_calc_desc),
                            accent = MaterialTheme.colorScheme.primary,
                        )
                        FeatureRow(
                            icon = Icons.Rounded.SwapHoriz,
                            title = stringResource(R.string.about_feat_conv_title),
                            description = stringResource(R.string.about_feat_conv_desc),
                            accent = extended.cyan,
                        )
                        FeatureRow(
                            icon = Icons.Rounded.TableChart,
                            title = stringResource(R.string.about_feat_chart_title),
                            description = stringResource(R.string.about_feat_chart_desc),
                            accent = extended.purple,
                        )
                        FeatureRow(
                            icon = Icons.Rounded.DarkMode,
                            title = stringResource(R.string.about_feat_field_title),
                            description = stringResource(R.string.about_feat_field_desc),
                            accent = extended.emerald,
                        )
                    }
                }

                // ---- Quick reading guide ----
                PremiumGlassCard(
                    accentColor = extended.gold,
                    cornerRadius = 24.dp,
                    contentPadding = 20.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    SectionTitle(stringResource(R.string.about_section_guide), extended.gold)
                    Spacer(modifier = Modifier.height(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        StepRow("۱", stringResource(R.string.about_guide_step1), extended.gold)
                        StepRow("۲", stringResource(R.string.about_guide_step2), extended.gold)
                        StepRow("۳", stringResource(R.string.about_guide_step3), extended.gold)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(extended.cardSurfaceAlt)
                            .border(1.dp, extended.cardBorder, RoundedCornerShape(16.dp))
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(BandYellowBase, BandVioletBase, BandRedBase, BandGoldBase).forEach { band ->
                                Box(
                                    modifier = Modifier
                                        .size(width = 14.dp, height = 34.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(band)
                                        .border(0.8.dp, Color.Gray.copy(alpha = 0.35f), RoundedCornerShape(4.dp)),
                                )
                            }
                        }
                        Text(
                            text = stringResource(R.string.about_guide_example),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                // ---- Standard & accuracy ----
                PremiumGlassCard(
                    accentColor = extended.emerald,
                    cornerRadius = 24.dp,
                    contentPadding = 20.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = null,
                            tint = extended.emerald,
                            modifier = Modifier.size(22.dp),
                        )
                        Text(
                            text = stringResource(R.string.about_section_standard),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = stringResource(R.string.about_standard_body),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Justify,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(extended.emerald.copy(alpha = 0.10f))
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = extended.emerald,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = stringResource(R.string.about_standard_tip),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }

                // ---- Brand guide (expandable) ----
                PremiumGlassCard(
                    accentColor = MaterialTheme.colorScheme.primary,
                    cornerRadius = 22.dp,
                    contentPadding = 0.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showBrandGuide = !showBrandGuide }
                            .padding(horizontal = 18.dp, vertical = 15.dp)
                            .testTag("about_brand_guide_toggle"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Palette,
                                contentDescription = null,
                                tint = extended.cyan,
                                modifier = Modifier.size(20.dp),
                            )
                            Text(
                                text = stringResource(R.string.about_palette_title),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Icon(
                            imageVector = if (showBrandGuide) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = extended.subtleText,
                        )
                    }

                    AnimatedVisibility(visible = showBrandGuide) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            HorizontalDivider(color = extended.cardBorder)
                            brandSwatches.chunked(3).forEach { row ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    row.forEach { swatch ->
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(extended.cardSurfaceAlt)
                                                .border(1.dp, extended.cardBorder, RoundedCornerShape(12.dp))
                                                .padding(8.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .height(26.dp)
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(swatch.color)
                                                    .border(
                                                        0.8.dp,
                                                        Color.Gray.copy(alpha = 0.35f),
                                                        RoundedCornerShape(8.dp),
                                                    ),
                                            )
                                            Text(
                                                text = swatch.hex,
                                                fontFamily = JetBrainsMonoFontFamily,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface,
                                            )
                                        }
                                    }
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(extended.cardSurfaceAlt)
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "فونت فارسی: Vazirmatn",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "JetBrains Mono",
                                    fontFamily = JetBrainsMonoFontFamily,
                                    fontSize = 13.sp,
                                    color = extended.cyan,
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = stringResource(R.string.about_footer),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = extended.gold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.testTag("about_footer_text"),
                    )
                    Text(
                        text = stringResource(R.string.about_version),
                        style = MaterialTheme.typography.bodySmall,
                        color = extended.subtleText,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String, accent: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .size(width = 4.dp, height = 22.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(accent),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun HeroStat(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MetallicGold,
            textAlign = TextAlign.Center,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = IceWhite.copy(alpha = 0.9f),
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun DegreeChip(
    icon: ImageVector,
    text: String,
    accent: Color,
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color.White.copy(alpha = 0.08f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.45f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = IceWhite,
            )
        }
    }
}

@Composable
private fun AudienceChip(text: String, accent: Color) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.Medium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(accent.copy(alpha = 0.14f))
            .border(1.dp, accent.copy(alpha = 0.40f), RoundedCornerShape(50))
            .padding(horizontal = 14.dp, vertical = 6.dp),
    )
}

@Composable
private fun FeatureRow(
    icon: ImageVector,
    title: String,
    description: String,
    accent: Color,
) {
    val extended = ResistorAppTheme.extended
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(accent.copy(alpha = 0.14f))
                .border(1.dp, accent.copy(alpha = 0.30f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(24.dp),
            )
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = extended.subtleText,
            )
        }
    }
}

@Composable
private fun StepRow(number: String, text: String, accent: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(accent.copy(alpha = 0.16f))
                .border(1.dp, accent.copy(alpha = 0.45f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = accent,
            )
        }
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .weight(1f)
                .padding(top = 3.dp),
        )
    }
}
