package com.tech.domain.repository

import com.tech.core.remote.NetworkResult
import com.tech.core.remote.safeApiCallFlow
import com.tech.data.remote.ApiService
import com.tech.data.remote.dto.request.LoginRequest
import com.tech.data.remote.dto.request.RegisterRequest
import com.tech.domain.mapper.toDomain
import com.tech.domain.model.User
import com.tech.domain.model.UserListed
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

// Implementation of AuthRepository that handles authentication and user-related operations
// Uses ApiService to perform network requests and maps responses to domain models
// Wraps API calls in safeApiCallFlow to emit NetworkResult (Success, Error, Loading)
class AuthRepositoryImpl @Inject constructor(
    private val authApiService: ApiService
) : AuthRepository {

    override fun login(email: String, password: String): Flow<NetworkResult<User>> {
        return safeApiCallFlow {
            authApiService.login(LoginRequest(email, password))
        }.map { result ->
            when (result) {
                is NetworkResult.Success -> NetworkResult.Success(result.data.toDomain(email))
                is NetworkResult.Error -> result
                is NetworkResult.Loading -> result
            }
        }
    }

    override fun register(email: String, password: String): Flow<NetworkResult<User>> {
        return safeApiCallFlow {
            authApiService.register(RegisterRequest(email, password))
        }.map { result ->
            when (result) {
                is NetworkResult.Success -> NetworkResult.Success(result.data.toDomain(email))
                is NetworkResult.Error -> result
                is NetworkResult.Loading -> result
            }
        }
    }

    override fun getUsers(): Flow<NetworkResult<List<UserListed>>> {
        return safeApiCallFlow {
            authApiService.getUsers()
        }.map { result ->
            when (result) {
                is NetworkResult.Success -> NetworkResult.Success(result.data.data.map { it.toDomain() })
                is NetworkResult.Error -> result
                is NetworkResult.Loading -> result
            }
        }
    }

}
