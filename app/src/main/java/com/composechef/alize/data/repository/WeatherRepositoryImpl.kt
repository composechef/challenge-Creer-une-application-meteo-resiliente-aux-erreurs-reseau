package com.composechef.alize.data.repository

import com.composechef.alize.data.remote.WeatherApi
import com.composechef.alize.data.remote.toDomain
import com.composechef.alize.data.request
import com.composechef.alize.model.City
import com.composechef.alize.model.Forecast

class WeatherRepositoryImpl(private val api: WeatherApi) : WeatherRepository {
    override suspend fun searchCities(query: String): Result<List<City>> = request {
        api.searchCities(query).cities.map { it.toDomain() }
    }

    override suspend fun forecast(cityId: String): Result<Forecast> = request {
        api.forecast(cityId).toDomain()
    }
}
