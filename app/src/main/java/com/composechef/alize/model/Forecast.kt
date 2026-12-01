package com.composechef.alize.model

import java.time.OffsetDateTime

data class Forecast(
    val city: City,
    val updatedAt: OffsetDateTime,
    val current: CurrentWeather,
    val hourly: List<HourlyForecast>,
    val daily: List<DailyForecast>,
)
