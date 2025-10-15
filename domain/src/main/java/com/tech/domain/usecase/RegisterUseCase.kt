package com.tech.domain.usecase

import com.tech.core.remote.NetworkResult
import com.tech.domain.model.User
import com.tech.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Use case for registering a new user
// Encapsulates the logic to register a user through the AuthRepository
// Returns a Flow emitting NetworkResult<User> representing Success, Error, or Loading states
class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(email: String, password: String): Flow<NetworkResult<User>> {
        return authRepository.register(email, password)
    }
}