package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppScreen
import com.example.ui.components.CircuitTraceBackground
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.CalculatorScreen
import com.example.ui.screens.ColorChartScreen
import com.example.ui.screens.ConverterScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.theme.ResistorAppTheme
import com.example.ui.theme.ResistorTheme
import com.example.viewmodel.ResistorViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: ResistorViewModel = viewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(state.isDarkTheme) {
                val style = if (state.isDarkTheme) {
                    SystemBarStyle.dark(AndroidColor.TRANSPARENT)
                } else {
                    SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
                }
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }

            // Enforce full Persian RTL layout across the entire application
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                ResistorTheme(darkTheme = state.isDarkTheme) {
                    ResistorAppShell(viewModel = viewModel)
                }
            }
        }
    }
}

private data class RailNavItem(
    val screen: AppScreen,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

@Composable
private fun ResistorAppShell(viewModel: ResistorViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val extended = ResistorAppTheme.extended

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircuitTraceBackground()

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavigationRail = maxWidth >= 840.dp

                Row(modifier = Modifier.fillMaxSize()) {
                    if (useNavigationRail) {
                        val navItems = listOf(
                            RailNavItem(
                                screen = AppScreen.DASHBOARD,
                                label = stringResource(R.string.app_name),
                                selectedIcon = Icons.Rounded.Home,
                                unselectedIcon = Icons.Outlined.Home,
                            ),
                            RailNavItem(
                                screen = AppScreen.CALCULATOR,
                                label = stringResource(R.string.card_calculator_title),
                                selectedIcon = Icons.Rounded.Calculate,
                                unselectedIcon = Icons.Outlined.Calculate,
                            ),
                            RailNavItem(
                                screen = AppScreen.CONVERTER,
                                label = stringResource(R.string.card_converter_title),
                                selectedIcon = Icons.Rounded.SwapHoriz,
                                unselectedIcon = Icons.Outlined.SwapHoriz,
                            ),
                            RailNavItem(
                                screen = AppScreen.COLOR_CHART,
                                label = stringResource(R.string.card_chart_title),
                                selectedIcon = Icons.Rounded.Palette,
                                unselectedIcon = Icons.Outlined.Palette,
                            ),
                            RailNavItem(
                                screen = AppScreen.ABOUT,
                                label = stringResource(R.string.card_about_title),
                                selectedIcon = Icons.Rounded.Person,
                                unselectedIcon = Icons.Outlined.Person,
                            ),
                        )
                        NavigationRail(
                            containerColor = extended.cardSurface,
                            modifier = Modifier
                                .fillMaxHeight()
                                .background(extended.cardSurface)
                                .padding(vertical = 12.dp),
                        ) {
                            Spacer(modifier = Modifier.height(16.dp))
                            navItems.forEach { item ->
                                val selected = state.currentScreen == item.screen
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { viewModel.navigateTo(item.screen) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label,
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = item.label,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    },
                                )
                            }
                        }
                    }

                    AnimatedContent(
                        targetState = state.currentScreen,
                        transitionSpec = {
                            val enteringSecondary = targetState != AppScreen.DASHBOARD &&
                                initialState == AppScreen.DASHBOARD
                            val returningHome = targetState == AppScreen.DASHBOARD
                            if (enteringSecondary) {
                                (slideInHorizontally(tween(260)) { -it / 5 } + fadeIn(tween(240))) togetherWith
                                    (slideOutHorizontally(tween(220)) { it / 6 } + fadeOut(tween(180)))
                            } else if (returningHome) {
                                (slideInHorizontally(tween(260)) { it / 5 } + fadeIn(tween(240))) togetherWith
                                    (slideOutHorizontally(tween(220)) { -it / 6 } + fadeOut(tween(180)))
                            } else {
                                fadeIn(tween(220)) togetherWith fadeOut(tween(180))
                            }
                        },
                        label = "screen_transition",
                        modifier = Modifier.weight(1f),
                    ) { screen ->
                        when (screen) {
                            AppScreen.DASHBOARD -> DashboardScreen(
                                isDarkTheme = state.isDarkTheme,
                                onToggleTheme = viewModel::toggleTheme,
                                onNavigate = viewModel::navigateTo,
                            )
                            AppScreen.CALCULATOR -> CalculatorScreen(
                                bandCount = state.calcBandCount,
                                bands = state.calcBands,
                                selectedBandIndex = state.selectedBandIndex,
                                result = state.calcResult,
                                isDarkTheme = state.isDarkTheme,
                                showBackButton = !useNavigationRail,
                                onBack = viewModel::navigateBack,
                                onToggleTheme = viewModel::toggleTheme,
                                onBandCountChange = viewModel::setCalcBandCount,
                                onSelectBand = viewModel::selectBand,
                                onSelectColor = viewModel::selectBandColor,
                                onReset = viewModel::resetCalculator,
                            )
                            AppScreen.CONVERTER -> ConverterScreen(
                                inputValue = state.converterInput,
                                unit = state.converterUnit,
                                bandCount = state.converterBandCount,
                                tolerance = state.converterTolerance,
                                tempCo = state.converterTempCo,
                                conversionResult = state.conversionResult,
                                isDarkTheme = state.isDarkTheme,
                                showBackButton = !useNavigationRail,
                                onBack = viewModel::navigateBack,
                                onToggleTheme = viewModel::toggleTheme,
                                onInputChange = viewModel::onConverterInputChange,
                                onUnitChange = viewModel::setConverterUnit,
                                onBandCountChange = viewModel::setConverterBandCount,
                                onToleranceChange = viewModel::setConverterTolerance,
                                onTempCoChange = viewModel::setConverterTempCo,
                                onPresetClick = viewModel::applyPreset,
                            )
                            AppScreen.COLOR_CHART -> ColorChartScreen(
                                selectedFilter = state.chartFilter,
                                isDarkTheme = state.isDarkTheme,
                                showBackButton = !useNavigationRail,
                                onBack = viewModel::navigateBack,
                                onToggleTheme = viewModel::toggleTheme,
                                onFilterChange = viewModel::setChartFilter,
                            )
                            AppScreen.ABOUT -> AboutScreen(
                                isDarkTheme = state.isDarkTheme,
                                showBackButton = !useNavigationRail,
                                onBack = viewModel::navigateBack,
                                onToggleTheme = viewModel::toggleTheme,
                            )
                        }
                    }
                }
            }
        }
    }
}
