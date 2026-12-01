package com.composechef.alize.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HourlyForecastDto(
    @SerialName("time")
    val time: String,
    @SerialName("temperature")
    val temperature: Double,
    @SerialName("condition")
    val condition: String,
    @SerialName("is_day")
    val isDay: Boolean,
    @SerialName("precipitation_probability")
    val precipitationProbability: Int,
)
