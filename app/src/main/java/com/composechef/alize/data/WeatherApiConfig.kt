package com.composechef.alize.data

import com.composechef.alize.data.WeatherApiConfig.baseUrl


/**
 * Centralisons de la Configuration de l'API météo
 */
object WeatherApiConfig {
    const val PRODUCTION_URL = "https://playground.composechef.com/api/v1/weather/"

    /** La ville affichée au premier lancement. */
    const val DEFAULT_CITY_ID = "dakar"

    /** L'adresse de l'API, toujours terminée par une barre oblique. */
    const val baseUrl: String = PRODUCTION_URL

    /**
     * Passe à `true` pendant le développement pour ajouter `chaos=true` à tes requêtes :
     * l'API renverra alors au hasard des erreurs et des réponses lentes.
     */
    const val chaos: Boolean = true

    /**
     * Passe à `true` pour ajouter `schema=next` à tes requêtes : l'API renverra alors la
     * prochaine version de ses réponses, avec de nouveaux champs et des conditions que ton app
     * ne connaît pas encore.
     */
    const val nextSchema: Boolean = false
}
