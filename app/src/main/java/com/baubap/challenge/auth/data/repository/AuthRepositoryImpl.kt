package com.baubap.challenge.auth.data.repository

import com.baubap.challenge.auth.data.mapper.LoginResponseMapper
import com.baubap.challenge.auth.data.mapper.RegisterResponseMapper
import com.baubap.challenge.auth.data.remote.RemoteAuthDataSource
import com.baubap.challenge.auth.data.remote.dto.LoginRequestDto
import com.baubap.challenge.auth.data.remote.dto.RegisterRequestDto
import com.baubap.challenge.auth.domain.exception.AuthException
import com.baubap.challenge.auth.domain.model.AuthCredentials
import com.baubap.challenge.auth.domain.model.AuthResult
import com.baubap.challenge.auth.domain.model.User
import com.baubap.challenge.auth.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val remoteAuthDataSource: RemoteAuthDataSource,
    private val registerResponseMapper: RegisterResponseMapper,
    private val loginResponseMapper: LoginResponseMapper
) : AuthRepository {

    override suspend fun register(credentials: AuthCredentials): AuthResult<User> {
        return try {
            val request = RegisterRequestDto(
                email = credentials.email,
                password = credentials.password
            )
            val response = remoteAuthDataSource.register(request)
            val user = registerResponseMapper.toUser(response, credentials.email)
            AuthResult.Success(user)
        } catch (e: AuthException) {
            AuthResult.Error(e)
        } catch (e: Exception) {
            AuthResult.Error(AuthException.UnknownException(e.message ?: "Unknown error"))
        }
    }

    override suspend fun login(credentials: AuthCredentials): AuthResult<User> {
        return try {
            val request = LoginRequestDto(
                email = credentials.email,
                password = credentials.password
            )
            val response = remoteAuthDataSource.login(request)
            val user = loginResponseMapper.toUser(response, credentials.email)
            AuthResult.Success(user)
        } catch (e: AuthException) {
            AuthResult.Error(e)
        } catch (e: Exception) {
            AuthResult.Error(AuthException.UnknownException(e.message ?: "Unknown error"))
        }
    }
}
