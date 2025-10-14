package com.tech.domain.loginusecase

import jakarta.inject.Inject


class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): NetworkResult<User> {
        if (email.isBlank() || password.isBlank()) {
            return NetworkResult.Error("Email and password cannot be empty")
        }
        return repository.login(email, password)
    }
}
