package com.baubap.challenge.navigation

import com.baubap.challenge.auth.domain.model.User
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import kotlinx.serialization.json.Json

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    private const val HOME_BASE = "home"
    const val HOME_ARG = "user"
    const val HOME = "$HOME_BASE/{$HOME_ARG}"

    fun home(user: User): String {
        val userJson = Json.encodeToString(user)
        val encodedUser = URLEncoder.encode(userJson, StandardCharsets.UTF_8.toString())
        return "$HOME_BASE/$encodedUser"
    }
}