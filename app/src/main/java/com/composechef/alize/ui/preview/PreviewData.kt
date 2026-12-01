package com.composechef.alize.ui.preview

import com.composechef.alize.model.City
import com.composechef.alize.model.CurrentWeather
import com.composechef.alize.model.DailyForecast
import com.composechef.alize.model.Forecast
import com.composechef.alize.model.HourlyForecast
import com.composechef.alize.model.WeatherCondition
import java.time.LocalDate
import java.time.OffsetDateTime
import java.time.ZoneOffset

/** Des données d'exemple pour les previews. */
object PreviewData {
    val dakar = City(id = "dakar", name = "Dakar", country = "Sénégal")
    val kinshasa =
        City(id = "kinshasa", name = "Kinshasa", country = "République démocratique du Congo")
    val kisangani =
        City(id = "kisangani", name = "Kisangani", country = "République démocratique du Congo")

    private val now = OffsetDateTime.of(2026, 9, 25, 14, 0, 0, 0, ZoneOffset.UTC)
    private val conditions =
        listOf(
            WeatherCondition.PartlyCloudy,
            WeatherCondition.Clear,
            WeatherCondition.Cloudy,
            WeatherCondition.Rain
        )

    val forecast = Forecast(
        city = dakar,
        updatedAt = now,
        current = CurrentWeather(
            temperature = 27.4,
            feelsLike = 29.1,
            condition = WeatherCondition.PartlyCloudy,
            isDay = true,
            humidity = 62,
            windSpeed = 14.3,
            precipitationProbability = 20,
        ),
        hourly = (0 until 24).map { offset ->
            val time = now.plusHours(offset.toLong())
            HourlyForecast(
                time = time,
                temperature = 27.4 - offset % 7,
                condition = conditions[offset % conditions.size],
                isDay = time.hour in 6..18,
                precipitationProbability = offset % 5 * 10,
            )
        },
        daily = (0 until 7).map { offset ->
            DailyForecast(
                date = LocalDate.of(2026, 9, 25).plusDays(offset.toLong()),
                minTemperature = 21.8 - offset % 3,
                maxTemperature = 28.6 + offset % 2,
                condition = conditions[offset % conditions.size],
                precipitationProbability = offset * 10,
            )
        },
    )
}
