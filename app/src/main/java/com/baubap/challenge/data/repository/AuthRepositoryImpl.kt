package com.baubap.challenge.data.repository

import com.baubap.challenge.data.remote.ApiService
import com.baubap.challenge.domain.model.error.DataError
import com.baubap.challenge.domain.model.error.IError
import com.baubap.challenge.domain.model.login.LoginRequest
import com.baubap.challenge.domain.model.login.LoginResponse
import com.baubap.challenge.domain.repository.IAuthRepository
import com.baubap.challenge.domain.model.register.RegisterRequest
import com.baubap.challenge.domain.model.register.RegisterResponse
import com.baubap.challenge.domain.utils.Result
import java.lang.Exception
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class AuthRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : IAuthRepository {

    override suspend fun register(request: RegisterRequest): Flow<Result<RegisterResponse, DataError.RegisterError>> {
        try {
            val result = apiService.register(request = request)
            if (result.isSuccessful) {
                return flowOf(
                    Result.Success(
                        data = RegisterResponse(
                            id = result.body()?.id ?: 0,
                            token = result.body()?.token ?: ""
                        )
                    )
                )
            } else {
                val error = when (result.code()) {
                    400 -> DataError.RegisterError.INVALID_DATA
                    401 -> DataError.RegisterError.INCORRECT_CREDENTIALS
                    403 -> DataError.RegisterError.ACCESS_DENIED
                    404 -> DataError.RegisterError.API_NOT_FOUND
                    500 -> DataError.RegisterError.API_ERROR
                    else -> DataError.RegisterError.UNKNOWN
                }
                return flowOf(Result.Error(error))
            }
        } catch (e: Exception) {
            val error = when (e) {
                is UnknownHostException -> DataError.RegisterError.CONNECTION_ERROR
                is SocketTimeoutException -> DataError.RegisterError.TIME_OUT_ERROR
                else -> DataError.RegisterError.UNKNOWN
            }
            return flowOf(Result.Error(error))
        }
    }

    override suspend fun login(request: LoginRequest): Flow<Result<LoginResponse, IError>> {
        try {
            val result = apiService.login(request = request)
            if (result.isSuccessful) {
                return flowOf(
                    Result.Success(
                        data = LoginResponse(
                            token = result.body()?.token ?: ""
                        )
                    )
                )
            } else {
                val error = when (result.code()) {
                    400 -> DataError.LoginError.INVALID_DATA
                    401 -> DataError.LoginError.INCORRECT_CREDENTIALS
                    403 -> DataError.LoginError.ACCESS_DENIED
                    404 -> DataError.LoginError.API_NOT_FOUND
                    500 -> DataError.LoginError.API_ERROR
                    else -> DataError.LoginError.UNKNOWN
                }
                return flowOf(Result.Error(error))
            }
        } catch (e: Exception) {
            val error = when (e) {
                is UnknownHostException -> DataError.LoginError.CONNECTION_ERROR
                is SocketTimeoutException -> DataError.LoginError.TIME_OUT_ERROR
                else -> DataError.LoginError.UNKNOWN
            }
            return flowOf(Result.Error(error))
        }
    }
}
