package com.composechef.alize.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.composechef.alize.R

/**
 * Les conditions renvoyées par l'API dans le champ `condition`.
 *
 * L'API peut ajouter de nouvelles valeurs à l'avenir : [fromApi] renvoie [Unknown] pour tout code
 * inconnu, au lieu de faire planter l'app.
 */
enum class WeatherCondition(
    val apiCode: String,
    @StringRes val label: Int,
    @DrawableRes private val dayIcon: Int,
    @DrawableRes private val nightIcon: Int = dayIcon,
) {
    Clear("clear", R.string.condition_clear, R.drawable.ic_weather_clear_day, R.drawable.ic_weather_clear_night),
    PartlyCloudy(
        "partly_cloudy",
        R.string.condition_partly_cloudy,
        R.drawable.ic_weather_partly_cloudy_day,
        R.drawable.ic_weather_partly_cloudy_night,
    ),
    Cloudy("cloudy", R.string.condition_cloudy, R.drawable.ic_weather_cloudy),
    Fog("fog", R.string.condition_fog, R.drawable.ic_weather_fog),
    Drizzle("drizzle", R.string.condition_drizzle, R.drawable.ic_weather_drizzle),
    Rain("rain", R.string.condition_rain, R.drawable.ic_weather_rain),
    Thunderstorm("thunderstorm", R.string.condition_thunderstorm, R.drawable.ic_weather_thunderstorm),
    Snow("snow", R.string.condition_snow, R.drawable.ic_weather_snow),
    Unknown("unknown", R.string.condition_unknown, R.drawable.ic_weather_unknown);

    /** L'icône à afficher, selon qu'il fait jour ou nuit. */
    @DrawableRes
    fun icon(isDay: Boolean): Int = if (isDay) dayIcon else nightIcon

    companion object {
        fun fromApi(code: String): WeatherCondition = entries.firstOrNull { it.apiCode == code } ?: Unknown
    }
}
