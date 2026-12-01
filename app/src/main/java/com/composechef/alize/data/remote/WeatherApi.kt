package com.composechef.alize.data.remote

import com.composechef.alize.data.WeatherApiConfig
import com.composechef.alize.data.remote.dto.CitiesResponse
import com.composechef.alize.data.remote.dto.ForecastResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class WeatherApi(private val client: HttpClient) {
    suspend fun searchCities(query: String): CitiesResponse {
        return client.get(endpoint("cities")) {
            parameter("query", query)
            devSwitches()
        }.body()
    }

    suspend fun forecast(cityId: String): ForecastResponse {
        return client.get(endpoint("forecast")) {
            parameter("city", cityId)
            devSwitches()
        }.body()
    }

    // L'adresse est lue à chaque requête : les tests la remplacent par celle d'un serveur local.
    private fun endpoint(path: String): String = WeatherApiConfig.baseUrl + path

    // Les interrupteurs du playground, activés pendant le développement.
    private fun HttpRequestBuilder.devSwitches() {
        if (WeatherApiConfig.chaos) parameter("chaos", true)
        if (WeatherApiConfig.nextSchema) parameter("schema", "next")
    }
}
