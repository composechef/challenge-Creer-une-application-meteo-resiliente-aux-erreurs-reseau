package com.composechef.alize.data.repository

import com.composechef.alize.model.City
import com.composechef.alize.model.Forecast

interface WeatherRepository {
    suspend fun searchCities(query: String): Result<List<City>>

    suspend fun forecast(cityId: String): Result<Forecast>
}
