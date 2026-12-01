package com.composechef.alize.ui.features.search

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.composechef.alize.di.LocalAppContainer
import com.composechef.alize.model.City

/** Relie [SearchScreen] à son ViewModel. */
@Composable
fun SearchRoute(onCitySelected: (City) -> Unit, onBack: () -> Unit) {
    val container = LocalAppContainer.current
    val viewModel = viewModel { SearchViewModel(container.weatherRepository) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SearchScreen(
        uiState = uiState,
        onQueryChange = viewModel::onQueryChange,
        onRetry = viewModel::retry,
        onCitySelected = onCitySelected,
        onBack = onBack,
    )
}
