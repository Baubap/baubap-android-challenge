package com.baubap.challenge.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavigationScreens {

    @Serializable
    object RegisterScreen : NavigationScreens()

    @Serializable
    object LoginScreen : NavigationScreens()

    @Serializable
    object HomeScreen : NavigationScreens()
}
