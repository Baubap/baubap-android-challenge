package com.baubap.challenge.auth.domain.exception

sealed class AuthException(message: String) : Exception(message) {
    class InvalidCredentialsException(message: String = "Invalid credentials") : AuthException(message)
    class NetworkException(message: String = "Network error") : AuthException(message)
    class ServerException(message: String = "Server error") : AuthException(message)
    class UnknownException(message: String = "Unknown error") : AuthException(message)
    class ValidationException(message: String) : AuthException(message)
}
