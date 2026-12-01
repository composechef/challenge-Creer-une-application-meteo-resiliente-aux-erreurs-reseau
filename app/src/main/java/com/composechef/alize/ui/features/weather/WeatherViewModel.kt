package com.composechef.alize.ui.features.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.composechef.alize.data.repository.WeatherRepository
import com.composechef.alize.ui.format.messageRes
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val cityId: String,
    private val repository: WeatherRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        load()
    }

    fun retry() {
        _uiState.value = WeatherUiState.Loading
        load()
    }

    fun refresh() {
        val current = _uiState.value
        if (current !is WeatherUiState.Success) {
            retry()
            return
        }
        if (current.isRefreshing) return
        _uiState.value = current.copy(isRefreshing = true, refreshError = null)
        load()
    }

    fun onRefreshErrorShown() {
        _uiState.update { state ->
            if (state is WeatherUiState.Success) state.copy(refreshError = null) else state
        }
    }

    private fun load() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            val newState = repository.forecast(cityId).fold(
                onSuccess = { forecast -> WeatherUiState.Success(forecast) },
                onFailure = { error ->
                    when (val previous = _uiState.value) {
                        // On garde ce qui est affiché et on prévient l'utilisateur.
                        is WeatherUiState.Success -> previous.copy(
                            isRefreshing = false,
                            refreshError = error.messageRes()
                        )

                        else -> WeatherUiState.Error(error.messageRes())
                    }
                },
            )
            _uiState.value = newState
        }
    }
}
