package com.composechef.alize.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CitiesResponse(
    @SerialName("cities")
    val cities: List<CityDto>,
)
