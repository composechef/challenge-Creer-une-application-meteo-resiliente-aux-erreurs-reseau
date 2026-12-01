package com.composechef.alize.data

/** Les erreurs que le reste de l'app sait gérer, sans rien connaître de Ktor. */
sealed class WeatherError(cause: Throwable) : Exception(cause) {
    class Network(cause: Throwable) : WeatherError(cause)

    class Server(cause: Throwable) : WeatherError(cause)

    class RateLimited(val retryAfterSeconds: Long?, cause: Throwable) : WeatherError(cause)

    class CityNotFound(cause: Throwable) : WeatherError(cause)

    class Unexpected(cause: Throwable) : WeatherError(cause)
}
