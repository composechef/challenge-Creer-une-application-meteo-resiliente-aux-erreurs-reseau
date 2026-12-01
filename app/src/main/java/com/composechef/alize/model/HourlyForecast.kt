package com.composechef.alize.model

import java.time.OffsetDateTime

data class HourlyForecast(
    val time: OffsetDateTime,
    val temperature: Double,
    val condition: WeatherCondition,
    val isDay: Boolean,
    val precipitationProbability: Int,
)
