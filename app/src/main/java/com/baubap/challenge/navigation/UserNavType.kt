package com.baubap.challenge.navigation

import android.os.Bundle
import androidx.navigation.NavType
import com.baubap.challenge.auth.domain.model.User
import kotlinx.serialization.json.Json

val UserNavType = object : NavType<User>(isNullableAllowed = false) {
    override fun get(bundle: Bundle, key: String): User? {
        return bundle.getParcelable(key)
    }

    override fun parseValue(value: String): User {
        return Json.decodeFromString<User>(value)
    }

    override fun put(bundle: Bundle, key: String, value: User) {
        bundle.putParcelable(key, value)
    }
}