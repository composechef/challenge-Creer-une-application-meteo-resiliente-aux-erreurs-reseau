package com.composechef.alize.model

data class CurrentWeather(
    val temperature: Double,
    val feelsLike: Double,
    val condition: WeatherCondition,
    val isDay: Boolean,
    val humidity: Int,
    val windSpeed: Double,
    val precipitationProbability: Int,
)
