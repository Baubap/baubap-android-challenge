package com.tech.domain.usecase

import com.tech.core.remote.NetworkResult
import com.tech.domain.model.UserListed
import com.tech.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

// Use case for retrieving a list of users
// Encapsulates the logic to get users from the AuthRepository
// Returns a Flow emitting NetworkResult with a list of UserListed domain models
class GetUsersUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(): Flow<NetworkResult<List<UserListed>>> {
        return authRepository.getUsers()
    }
}