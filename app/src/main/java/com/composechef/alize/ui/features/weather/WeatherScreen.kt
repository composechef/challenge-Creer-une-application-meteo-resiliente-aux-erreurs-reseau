package com.composechef.alize.ui.features.weather

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.composechef.alize.R
import com.composechef.alize.model.Forecast
import com.composechef.alize.ui.preview.PreviewData
import com.composechef.alize.ui.theme.AlizeTheme
import com.composechef.alize.ui.features.weather.components.CurrentWeatherCard
import com.composechef.alize.ui.features.weather.components.DailyForecastList
import com.composechef.alize.ui.features.weather.components.ErrorState
import com.composechef.alize.ui.features.weather.components.HourlyForecastRow
import com.composechef.alize.ui.features.weather.components.LoadingState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    uiState: WeatherUiState,
    onRetry: () -> Unit,
    onRefresh: () -> Unit,
    onSearchClick: () -> Unit,
    onRefreshErrorShown: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val resources = LocalResources.current
    val refreshError = (uiState as? WeatherUiState.Success)?.refreshError

    // L'erreur d'actualisation reste dans l'état et n'est effacée qu'une fois le snackbar fermé.
    // Si l'écran tourne pendant l'affichage, l'effet est annulé avant onRefreshErrorShown() :
    // l'erreur est toujours là et le snackbar réapparaît. Avec un Channel, l'événement serait
    // déjà consommé et le message perdu.
    LaunchedEffect(refreshError) {
        if (refreshError != null) {
            snackbarHostState.showSnackbar(
                resources.getString(R.string.refresh_failed) + ". " + resources.getString(
                    refreshError
                ),
            )
            onRefreshErrorShown()
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                actions = {
                    IconButton(onClick = onSearchClick) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = stringResource(R.string.action_search)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        when (uiState) {
            WeatherUiState.Loading -> LoadingState(
                modifier = Modifier.padding(innerPadding)
            )

            is WeatherUiState.Error -> ErrorState(
                message = uiState.message,
                onRetry = onRetry,
                modifier = Modifier.padding(innerPadding)
            )

            is WeatherUiState.Success -> PullToRefreshBox(
                isRefreshing = uiState.isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
            ) {
                WeatherContent(forecast = uiState.forecast)
            }
        }
    }
}

@Composable
private fun WeatherContent(forecast: Forecast) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item("current-weather") {
            CurrentWeatherCard(
                city = forecast.city,
                current = forecast.current,
                updatedAt = forecast.updatedAt,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item("hourly-forecast-header") {
            SectionTitle(text = stringResource(R.string.section_hourly))
        }
        item("hourly-forecast") {
            HourlyForecastRow(hourly = forecast.hourly)
        }
        item("daily-forecast-header") {
            SectionTitle(text = stringResource(R.string.section_daily))
        }
        item("daily-forecast") {
            DailyForecastList(
                daily = forecast.daily,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
    )
}

@Preview(showBackground = true)
@Composable
private fun WeatherScreenSuccessPreview() {
    AlizeTheme {
        WeatherScreen(
            uiState = WeatherUiState.Success(PreviewData.forecast),
            onRetry = {},
            onRefresh = {},
            onSearchClick = {},
            onRefreshErrorShown = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WeatherScreenSuccessDarkPreview() {
    AlizeTheme(darkTheme = true) {
        WeatherScreen(
            uiState = WeatherUiState.Success(PreviewData.forecast),
            onRetry = {},
            onRefresh = {},
            onSearchClick = {},
            onRefreshErrorShown = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WeatherScreenLoadingPreview() {
    AlizeTheme {
        WeatherScreen(
            uiState = WeatherUiState.Loading,
            onRetry = {},
            onRefresh = {},
            onSearchClick = {},
            onRefreshErrorShown = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WeatherScreenErrorPreview() {
    AlizeTheme {
        WeatherScreen(
            uiState = WeatherUiState.Error(R.string.error_network),
            onRetry = {},
            onRefresh = {},
            onSearchClick = {},
            onRefreshErrorShown = {},
        )
    }
}
