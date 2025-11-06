package com.baubap.challenge.auth.domain.usecase

import com.baubap.challenge.auth.domain.model.AuthCredentials
import com.baubap.challenge.auth.domain.model.AuthResult
import com.baubap.challenge.auth.domain.model.User
import com.baubap.challenge.auth.domain.repository.AuthRepository

class RegisterUseCase(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): AuthResult<User> {
        val credentials = AuthCredentials(email, password)
        return authRepository.register(credentials)
    }
}