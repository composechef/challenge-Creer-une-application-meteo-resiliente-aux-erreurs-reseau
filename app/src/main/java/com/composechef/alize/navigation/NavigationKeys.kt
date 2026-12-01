package com.composechef.alize.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data class Weather(val cityId: String) : NavKey

@Serializable
data object Search : NavKey
