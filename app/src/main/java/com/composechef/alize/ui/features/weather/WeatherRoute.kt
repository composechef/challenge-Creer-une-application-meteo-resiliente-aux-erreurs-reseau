package com.composechef.alize.ui.features.weather

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.composechef.alize.di.LocalAppContainer

/** Relie [WeatherScreen] à son ViewModel. */
@Composable
fun WeatherRoute(cityId: String, onSearchClick: () -> Unit) {
    val container = LocalAppContainer.current
    val viewModel = viewModel { WeatherViewModel(cityId, container.weatherRepository) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    WeatherScreen(
        uiState = uiState,
        onRetry = viewModel::retry,
        onRefresh = viewModel::refresh,
        onSearchClick = onSearchClick,
        onRefreshErrorShown = viewModel::onRefreshErrorShown,
    )
}
