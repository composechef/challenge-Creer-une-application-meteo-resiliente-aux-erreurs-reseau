package com.composechef.alize.ui.features.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composechef.alize.data.repository.WeatherRepository
import com.composechef.alize.ui.format.messageRes
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class SearchViewModel(private val repository: WeatherRepository) : ViewModel() {

    private val query = MutableStateFlow("")
    private val retryCount = MutableStateFlow(0)

    val uiState: StateFlow<SearchUiState> = query
        .map { it.trim() }
        // On attend que l'utilisateur arrête de taper avant d'appeler l'API.
        .debounce(300.milliseconds)
        .distinctUntilChanged()
        // Une nouvelle tentative relance la même recherche sans modifier la saisie.
        .combine(retryCount) { text, _ -> text }
        // Une nouvelle saisie annule la recherche précédente.
        .flatMapLatest { text ->
            if (text.length < 2) {
                flowOf(SearchUiState.Idle)
            } else {
                search(text)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = SearchUiState.Idle
        )

    fun onQueryChange(value: String) {
        query.value = value
    }

    fun retry() {
        retryCount.update { it + 1 }
    }

    private fun search(text: String): Flow<SearchUiState> = flow {
        emit(SearchUiState.Loading)
        val result = repository.searchCities(text).fold(
            onSuccess = { cities ->
                if (cities.isEmpty()) SearchUiState.Empty else SearchUiState.Results(cities)
            },
            onFailure = { error -> SearchUiState.Error(error.messageRes()) },
        )
        emit(result)
    }
}
