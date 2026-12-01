package com.composechef.alize.ui.format

import androidx.annotation.StringRes
import com.composechef.alize.R
import com.composechef.alize.data.WeatherError

/** Le message à afficher quand un [Result] du repository échoue. */
@StringRes
fun Throwable.messageRes(): Int = (this as? WeatherError)?.messageRes() ?: R.string.error_unknown

@StringRes
fun WeatherError.messageRes(): Int =
    when (this) {
        is WeatherError.Network -> R.string.error_network
        is WeatherError.Server -> R.string.error_server
        is WeatherError.RateLimited -> R.string.error_rate_limited
        is WeatherError.CityNotFound -> R.string.error_city_not_found
        is WeatherError.Unexpected -> R.string.error_unknown
    }
