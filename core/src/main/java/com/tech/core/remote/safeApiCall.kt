package com.tech.core.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.Response
import java.io.IOException

fun <T> safeApiCallFlow(
    apiCall: suspend () -> Response<T>
): Flow<NetworkResult<T>> = flow {
    emit(NetworkResult.Loading)

    try {
        val response = apiCall() ?: run {
            emit(NetworkResult.Error("Response was null"))
            return@flow
        }

        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                emit(NetworkResult.Success(body))
            } else {
                emit(NetworkResult.Error("Response body is null", response.code()))
            }
        } else {
            val errorMsg = try {
                response.errorBody()?.string()?.takeIf { it.isNotBlank() }
            } catch (e: Exception) {
                null
            } ?: "Unknown server error"

            emit(NetworkResult.Error(errorMsg, response.code()))
        }
    } catch (e: IOException) {
        emit(NetworkResult.Error("Network error: ${e.message}"))
    } catch (e: IllegalArgumentException) {
        // Este catch específico previene el crash que mencionas
        emit(NetworkResult.Error("Illegal argument: ${e.message}"))
    } catch (e: Exception) {
        emit(NetworkResult.Error("Unexpected error: ${e.message}"))
    }
}.flowOn(Dispatchers.IO)
