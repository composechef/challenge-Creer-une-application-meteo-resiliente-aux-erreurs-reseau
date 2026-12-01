package com.composechef.alize.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentWeatherDto(
    @SerialName("temperature")
    val temperature: Double,
    @SerialName("feels_like")
    val feelsLike: Double,
    @SerialName("condition")
    val condition: String,
    @SerialName("is_day")
    val isDay: Boolean,
    @SerialName("humidity")
    val humidity: Int,
    @SerialName("wind_speed")
    val windSpeed: Double,
    @SerialName("precipitation_probability")
    val precipitationProbability: Int,
)
