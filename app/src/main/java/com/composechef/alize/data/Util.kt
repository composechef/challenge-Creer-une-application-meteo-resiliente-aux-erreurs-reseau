package com.composechef.alize.data

import io.ktor.client.plugins.ResponseException
import io.ktor.http.HttpHeaders
import kotlinx.coroutines.CancellationException
import java.io.IOException

/** Traduit les exceptions de Ktor en [WeatherError] */
suspend fun <T> request(block: suspend () -> T): Result<T> = try {
    Result.success(block())
} catch (exception: CancellationException) {
    // Toujours renvoyer CancellationException
    throw exception
} catch (exception: ResponseException) {
    Result.failure(exception.toWeatherError())
} catch (exception: IOException) {
    // Pas de réseau, serveur injoignable ou délai dépassé.
    Result.failure(WeatherError.Network(exception))
} catch (exception: Exception) {
    Result.failure(WeatherError.Unexpected(exception))
}

fun ResponseException.toWeatherError(): WeatherError = when (response.status.value) {
    404 -> WeatherError.CityNotFound(this)
    429 -> WeatherError.RateLimited(
        retryAfterSeconds = response.headers[HttpHeaders.RetryAfter]?.toLongOrNull(),
        cause = this
    )

    in 500..599 -> WeatherError.Server(this)
    else -> WeatherError.Unexpected(this)
}