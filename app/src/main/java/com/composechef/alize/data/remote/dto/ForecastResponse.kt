package com.composechef.alize.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ForecastResponse(
    @SerialName("city")
    val city: CityDto,
    @SerialName("updated_at")
    val updatedAt: String,
    @SerialName("current")
    val current: CurrentWeatherDto,
    @SerialName("hourly")
    val hourly: List<HourlyForecastDto>,
    @SerialName("daily")
    val daily: List<DailyForecastDto>,
)
