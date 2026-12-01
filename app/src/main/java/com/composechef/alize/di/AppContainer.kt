package com.composechef.alize.di

import androidx.compose.runtime.staticCompositionLocalOf
import com.composechef.alize.data.repository.WeatherRepositoryImpl
import com.composechef.alize.data.repository.WeatherRepository
import com.composechef.alize.data.remote.WeatherApi
import com.composechef.alize.data.remote.createHttpClient

/** Construit les dépendances de l'app une seule fois. Deux écrans ne justifient pas encore un framework d'injection des dépendances. */
class AppContainer {
    private val httpClient = createHttpClient()

    val weatherRepository: WeatherRepository = WeatherRepositoryImpl(WeatherApi(httpClient))
}

val LocalAppContainer = staticCompositionLocalOf<AppContainer> { error("AppContainer n'est pas fourni.") }
