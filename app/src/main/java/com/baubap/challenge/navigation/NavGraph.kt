package com.baubap.challenge.navigation

import kotlinx.serialization.Serializable

sealed class Route {
    @Serializable
    data object Home : Route()

    @Serializable
    data object Register : Route()

    @Serializable
    data object Login : Route()
}
