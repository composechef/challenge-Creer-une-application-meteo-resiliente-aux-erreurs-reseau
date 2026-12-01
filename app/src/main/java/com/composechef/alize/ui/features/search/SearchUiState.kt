package com.composechef.alize.ui.features.search

import androidx.annotation.StringRes
import com.composechef.alize.model.City

sealed interface SearchUiState {
    /** Moins de deux caractères saisis : on n'interroge pas l'API. */
    data object Idle : SearchUiState

    data object Loading : SearchUiState

    data class Results(val cities: List<City>) : SearchUiState

    data object Empty : SearchUiState

    data class Error(@StringRes val message: Int) : SearchUiState
}
