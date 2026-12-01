package com.composechef.alize.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.composechef.alize.data.WeatherApiConfig
import com.composechef.alize.ui.features.search.SearchRoute
import com.composechef.alize.ui.features.weather.WeatherRoute

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Weather(WeatherApiConfig.DEFAULT_CITY_ID))

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<Weather> { key ->
                WeatherRoute(
                    cityId = key.cityId,
                    onSearchClick = { backStack.add(Search) }
                )
            }
            entry<Search> {
                SearchRoute(
                    onCitySelected = { city ->
                        backStack.clear()
                        backStack.add(Weather(city.id))
                    },
                    onBack = { backStack.removeLastOrNull() },
                )
            }
        },
    )
}
