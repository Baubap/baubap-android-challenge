package com.baubap.challenge.auth.domain.validator

class EmailValidator {
    fun isValid(email: String): Boolean {
        if (email.isBlank()) return false

        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
        return emailRegex.matches(email)
    }

    fun getErrorMessage(email: String): String? {
        return when {
            email.isBlank() -> "Email is required"
            !isValid(email) -> "Invalid email format"
            else -> null
        }
    }
}
