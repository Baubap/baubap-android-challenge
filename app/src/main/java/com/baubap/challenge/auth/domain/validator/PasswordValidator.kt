package com.baubap.challenge.auth.domain.validator

class PasswordValidator {
    companion object {
        const val MIN_PASSWORD_LENGTH = 6
    }

    fun isValid(password: String): Boolean {
        return password.length >= MIN_PASSWORD_LENGTH
    }

    fun getErrorMessage(password: String): String? {
        return when {
            password.isBlank() -> "Password is required"
            password.length < MIN_PASSWORD_LENGTH -> "Password must be at least $MIN_PASSWORD_LENGTH characters"
            else -> null
        }
    }

    fun passwordsMatch(password: String, confirmPassword: String): Boolean {
        return password == confirmPassword
    }

    fun getPasswordMatchErrorMessage(password: String, confirmPassword: String): String? {
        return if (!passwordsMatch(password, confirmPassword)) {
            "Passwords do not match"
        } else {
            null
        }
    }
}
