package com.composechef.alize.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DailyForecastDto(
    @SerialName("date")
    val date: String,
    @SerialName("min_temperature")
    val minTemperature: Double,
    @SerialName("max_temperature")
    val maxTemperature: Double,
    @SerialName("condition")
    val condition: String,
    @SerialName("precipitation_probability")
    val precipitationProbability: Int,
)
