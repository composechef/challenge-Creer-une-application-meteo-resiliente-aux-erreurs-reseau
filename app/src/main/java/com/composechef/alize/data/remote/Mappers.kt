package com.composechef.alize.data.remote

import com.composechef.alize.data.remote.dto.CityDto
import com.composechef.alize.data.remote.dto.CurrentWeatherDto
import com.composechef.alize.data.remote.dto.DailyForecastDto
import com.composechef.alize.data.remote.dto.ForecastResponse
import com.composechef.alize.data.remote.dto.HourlyForecastDto
import com.composechef.alize.model.City
import com.composechef.alize.model.CurrentWeather
import com.composechef.alize.model.DailyForecast
import com.composechef.alize.model.Forecast
import com.composechef.alize.model.HourlyForecast
import com.composechef.alize.model.WeatherCondition
import java.time.LocalDate
import java.time.OffsetDateTime

fun CityDto.toDomain(): City = City(id = id, name = name, country = country)

fun ForecastResponse.toDomain(): Forecast = Forecast(
    city = city.toDomain(),
    updatedAt = OffsetDateTime.parse(updatedAt),
    current = current.toDomain(),
    hourly = hourly.map { it.toDomain() },
    daily = daily.map { it.toDomain() },
)

private fun CurrentWeatherDto.toDomain(): CurrentWeather = CurrentWeather(
    temperature = temperature,
    feelsLike = feelsLike,
    condition = WeatherCondition.fromApi(condition),
    isDay = isDay,
    humidity = humidity,
    windSpeed = windSpeed,
    precipitationProbability = precipitationProbability,
)

private fun HourlyForecastDto.toDomain(): HourlyForecast = HourlyForecast(
    time = OffsetDateTime.parse(time),
    temperature = temperature,
    condition = WeatherCondition.fromApi(condition),
    isDay = isDay,
    precipitationProbability = precipitationProbability,
)

private fun DailyForecastDto.toDomain(): DailyForecast = DailyForecast(
    date = LocalDate.parse(date),
    minTemperature = minTemperature,
    maxTemperature = maxTemperature,
    condition = WeatherCondition.fromApi(condition),
    precipitationProbability = precipitationProbability,
)
