package com.baubap.challenge.auth.data.remote

import com.baubap.challenge.auth.data.remote.dto.ErrorResponseDto
import com.baubap.challenge.auth.data.remote.dto.LoginRequestDto
import com.baubap.challenge.auth.data.remote.dto.LoginResponseDto
import com.baubap.challenge.auth.data.remote.dto.RegisterRequestDto
import com.baubap.challenge.auth.data.remote.dto.RegisterResponseDto
import com.baubap.challenge.auth.domain.exception.AuthException
import kotlinx.serialization.json.Json
import retrofit2.Response
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class RemoteAuthDataSource(
    private val apiService: ApiService
) {
    suspend fun register(request: RegisterRequestDto): RegisterResponseDto {
        return try {
            val response = apiService.register(request)
            handleResponse(response)
        } catch (e: Exception) {
            throw handleException(e)
        }
    }

    suspend fun login(request: LoginRequestDto): LoginResponseDto {
        return try {
            val response = apiService.login(request)
            handleResponse(response)
        } catch (e: Exception) {
            throw handleException(e)
        }
    }

    private fun <T> handleResponse(response: Response<T>): T {
        return if (response.isSuccessful && response.body() != null) {
            response.body()!!
        } else {
            val errorBody = response.errorBody()?.string()
            val errorMessage = try {
                val errorResponse = Json.decodeFromString<ErrorResponseDto>(errorBody!!)
                errorResponse.error
            } catch (e: Exception) {
                when (response.code()) {
                    400 -> "Invalid data. Please check your input."
                    401 -> "Invalid credentials."
                    403 -> "Access denied."
                    404 -> "Service not found."
                    500 -> "Server error. Please try again later."
                    else -> "Unknown error. Code: ${response.code()}"
                }
            }

            throw when (response.code()) {
                401 -> AuthException.InvalidCredentialsException(errorMessage)
                in 500..599 -> AuthException.ServerException(errorMessage)
                else -> AuthException.UnknownException(errorMessage)
            }
        }
    }

    private fun handleException(exception: Exception): AuthException {
        return when (exception) {
            is AuthException -> exception
            is UnknownHostException -> AuthException.NetworkException("No internet connection. Please check your network.")
            is SocketTimeoutException -> AuthException.NetworkException("Connection timeout. Please try again.")
            else -> AuthException.UnknownException(exception.message ?: "Unknown error occurred")
        }
    }
}
