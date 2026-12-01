package com.composechef.alize.ui.features.weather

import androidx.annotation.StringRes
import com.composechef.alize.model.Forecast

sealed interface WeatherUiState {
    /** Premier chargement, rien à afficher encore. */
    data object Loading : WeatherUiState

    /** Le premier chargement a échoué. */
    data class Error(@StringRes val message: Int) : WeatherUiState

    /**
     * Des données sont affichées. Une actualisation peut être en cours ([isRefreshing]) ou avoir
     * échoué ([refreshError]) : dans les deux cas, on garde les données précédentes à l'écran.
     */
    data class Success(
        val forecast: Forecast,
        val isRefreshing: Boolean = false,
        @StringRes val refreshError: Int? = null,
    ) : WeatherUiState
}
