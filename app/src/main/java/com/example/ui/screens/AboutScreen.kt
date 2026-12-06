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
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Tune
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
    val hex: String,
    val color: Color,
)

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
            BrandSwatch("Electric Blue", "#2563EB", ElectricBlue),
            BrandSwatch("Bright Cyan", "#22D3EE", BrightCyan),
            BrandSwatch("Metallic Gold", "#FBBF24", MetallicGold),
            BrandSwatch("Ice White", "#F6F9FF", IceWhite),
            BrandSwatch("Electronic Purple", "#7C5CFF", ElectronicPurple),
            BrandSwatch("Emerald Green", "#10B981", EmeraldGreen),
            BrandSwatch("Deep Navy", "#131F3D", DeepNavy),
            BrandSwatch("Light Gray", "#EBF1FA", LightGray),
            BrandSwatch("Dark Slate", "#1E293B", DarkSlate),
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
                // Hero Developer Profile Card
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
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // 3D Engineering Profile Medallion
                    Box(
                        modifier = Modifier
                            .size(128.dp)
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

                    // Engineering Degrees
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
                }

                // Exact Requested Persian Description Quote Card
                PremiumGlassCard(
                    accentColor = extended.gold,
                    cornerRadius = 24.dp,
                    contentPadding = 20.dp,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(R.string.about_description),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Justify,
                        lineHeight = 29.sp,
                        modifier = Modifier.testTag("about_description_text"),
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = extended.cardBorder)
                    Spacer(modifier = Modifier.height(14.dp))

                    // 3 Technical Highlight Pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        FeatureBadge(
                            icon = Icons.Rounded.OfflinePin,
                            label = stringResource(R.string.about_feature_offline),
                            accent = extended.emerald,
                            modifier = Modifier.weight(1f),
                        )
                        FeatureBadge(
                            icon = Icons.Rounded.Tune,
                            label = stringResource(R.string.about_feature_bands),
                            accent = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f),
                        )
                        FeatureBadge(
                            icon = Icons.Rounded.Verified,
                            label = stringResource(R.string.about_feature_iec),
                            accent = extended.cyan,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }

                // Expandable Brand Visual Identity Guide (Palette & Typography)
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
                                                fontSize = 10.sp,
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
                                    fontSize = 11.sp,
                                    color = extended.cyan,
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Footer & Version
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
private fun FeatureBadge(
    icon: ImageVector,
    label: String,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(extended.cardSurfaceAlt)
            .border(1.dp, accent.copy(alpha = 0.25f), RoundedCornerShape(14.dp))
            .padding(vertical = 10.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accent,
            modifier = Modifier.size(20.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 1,
        )
    }
}
