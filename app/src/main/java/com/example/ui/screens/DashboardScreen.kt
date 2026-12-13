package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForwardIos
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AppScreen
import com.example.ui.components.ThemeTogglePill
import com.example.ui.theme.BandBlackBase
import com.example.ui.theme.BandBrownBase
import com.example.ui.theme.BandRedBase
import com.example.ui.theme.BrightCyan
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectronicPurple
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.IceWhite
import com.example.ui.theme.MetallicGold
import com.example.ui.theme.ResistorAppTheme

private data class DashboardMenuItem(
    val screen: AppScreen,
    @StringRes val titleRes: Int,
    @StringRes val descRes: Int,
    @DrawableRes val iconRes: Int,
    val accentStart: Color,
    val accentEnd: Color,
    val testTag: String,
)

@Composable
fun DashboardScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onNavigate: (AppScreen) -> Unit,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val menuItems = remember {
        listOf(
            DashboardMenuItem(
                screen = AppScreen.CALCULATOR,
                titleRes = R.string.card_calculator_title,
                descRes = R.string.card_calculator_desc,
                iconRes = R.drawable.img_icon_calculator_1796584728508,
                accentStart = ElectricBlue,
                accentEnd = BrightCyan,
                testTag = "menu_card_calculator",
            ),
            DashboardMenuItem(
                screen = AppScreen.CONVERTER,
                titleRes = R.string.card_converter_title,
                descRes = R.string.card_converter_desc,
                iconRes = R.drawable.img_icon_converter_1796584729877,
                accentStart = ElectronicPurple,
                accentEnd = ElectricBlue,
                testTag = "menu_card_converter",
            ),
            DashboardMenuItem(
                screen = AppScreen.COLOR_CHART,
                titleRes = R.string.card_chart_title,
                descRes = R.string.card_chart_desc,
                iconRes = R.drawable.img_icon_chart_1796584732214,
                accentStart = MetallicGold,
                accentEnd = EmeraldGreen,
                testTag = "menu_card_chart",
            ),
            DashboardMenuItem(
                screen = AppScreen.ABOUT,
                titleRes = R.string.card_about_title,
                descRes = R.string.card_about_desc,
                iconRes = R.drawable.img_icon_developer_1796584732237,
                accentStart = MetallicGold,
                accentEnd = DeepNavy,
                testTag = "menu_card_about",
            ),
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // Top Utility Row: Standard badge + Theme Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = extended.cardSurface,
                        border = BorderStroke(1.dp, extended.cardBorder),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Verified,
                                contentDescription = null,
                                tint = extended.cyan,
                                modifier = Modifier.size(15.dp),
                            )
                            Text(
                                text = stringResource(R.string.app_standard_badge),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = extended.cardSurface,
                        border = BorderStroke(1.dp, extended.emerald.copy(alpha = 0.35f)),
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.OfflinePin,
                                contentDescription = null,
                                tint = extended.emerald,
                                modifier = Modifier.size(14.dp),
                            )
                            Text(
                                text = stringResource(R.string.app_offline_badge),
                                style = MaterialTheme.typography.labelSmall,
                                color = extended.emerald,
                            )
                        }
                    }
                }

                ThemeTogglePill(
                    isDarkTheme = isDarkTheme,
                    onToggle = onToggleTheme,
                    showLabel = true,
                )
            }

            // Hero Brand Header Card
            val heroShape = RoundedCornerShape(28.dp)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 16.dp,
                        shape = heroShape,
                        ambientColor = ElectricBlue.copy(alpha = 0.25f),
                        spotColor = extended.shadowColor,
                    )
                    .clip(heroShape)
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
                        width = 1.2.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.55f),
                                BrightCyan.copy(alpha = 0.50f),
                                MetallicGold.copy(alpha = 0.45f),
                            ),
                        ),
                        shape = heroShape,
                    )
                    .padding(horizontal = 20.dp, vertical = 22.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    // Main 3D App Emblem
                    Box(
                        modifier = Modifier
                            .size(82.dp)
                            .shadow(12.dp, RoundedCornerShape(22.dp))
                            .clip(RoundedCornerShape(22.dp))
                            .background(DeepNavy)
                            .border(
                                width = 1.6.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(MetallicGold, BrightCyan.copy(alpha = 0.6f)),
                                ),
                                shape = RoundedCornerShape(22.dp),
                            ),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_app_icon_1796584726691),
                            contentDescription = stringResource(R.string.cd_app_logo),
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = IceWhite,
                        )
                        Text(
                            text = stringResource(R.string.app_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = extended.heroSubtitleTint,
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            listOf(
                                BandBrownBase,
                                BandBlackBase,
                                BandRedBase,
                                MetallicGold,
                            ).forEach { bandDot ->
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .height(4.dp)
                                        .clip(CircleShape)
                                        .background(bandDot)
                                        .border(0.4.dp, Color.White.copy(alpha = 0.35f), CircleShape),
                                )
                            }
                        }
                    }
                }
            }

            // 4 Premium 3D Menu Cards Grid (always consistent dimensions)
            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isWide = maxWidth >= 600.dp
                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        menuItems.forEach { item ->
                            DashboardCard3D(
                                item = item,
                                onClick = { onNavigate(item.screen) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            DashboardCard3D(
                                item = menuItems[0],
                                onClick = { onNavigate(menuItems[0].screen) },
                                modifier = Modifier.weight(1f),
                            )
                            DashboardCard3D(
                                item = menuItems[1],
                                onClick = { onNavigate(menuItems[1].screen) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            DashboardCard3D(
                                item = menuItems[2],
                                onClick = { onNavigate(menuItems[2].screen) },
                                modifier = Modifier.weight(1f),
                            )
                            DashboardCard3D(
                                item = menuItems[3],
                                onClick = { onNavigate(menuItems[3].screen) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f, fill = false))

            // Subtle Footer Signature
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(extended.gold),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.about_footer),
                    style = MaterialTheme.typography.bodySmall,
                    color = extended.subtleText,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun DashboardCard3D(
    item: DashboardMenuItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val extended = ResistorAppTheme.extended
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "card_press_scale",
    )

    val cardShape = RoundedCornerShape(24.dp)

    Column(
        modifier = modifier
            .scale(scale)
            .height(238.dp)
            .shadow(
                elevation = if (isPressed) 4.dp else 12.dp,
                shape = cardShape,
                ambientColor = item.accentStart.copy(alpha = 0.22f),
                spotColor = extended.shadowColor,
            )
            .clip(cardShape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        extended.cardSurface,
                        item.accentStart.copy(alpha = 0.055f).compositeOver(extended.cardSurface),
                    ),
                ),
            )
            .border(
                width = 1.2.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        item.accentStart.copy(alpha = 0.36f),
                        extended.cardBorder,
                    ),
                ),
                shape = cardShape,
            )
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = item.accentStart),
                onClick = onClick,
            )
            .padding(14.dp)
            .testTag(item.testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        // Luminous top accent bar + 3D rendered icon tile
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(18.dp))
                .background(DeepNavy)
                .border(
                    width = 1.dp,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            item.accentStart.copy(alpha = 0.55f),
                            item.accentEnd.copy(alpha = 0.28f),
                        ),
                    ),
                    shape = RoundedCornerShape(18.dp),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(id = item.iconRes),
                contentDescription = stringResource(item.titleRes),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .aspectRatio(1f, matchHeightConstraintsFirst = true),
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Persian title + concise description
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = stringResource(item.titleRes),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(item.accentStart.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForwardIos,
                        contentDescription = null,
                        tint = item.accentStart,
                        modifier = Modifier.size(11.dp),
                    )
                }
            }
            Text(
                text = stringResource(item.descRes),
                style = MaterialTheme.typography.labelSmall,
                color = extended.subtleText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
