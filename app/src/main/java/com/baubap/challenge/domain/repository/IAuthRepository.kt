package com.baubap.challenge.domain.repository

import com.baubap.challenge.domain.model.error.IError
import com.baubap.challenge.domain.model.login.LoginRequest
import com.baubap.challenge.domain.model.login.LoginResponse
import com.baubap.challenge.domain.model.register.RegisterRequest
import com.baubap.challenge.domain.model.register.RegisterResponse
import com.baubap.challenge.domain.utils.Result
import kotlinx.coroutines.flow.Flow

interface IAuthRepository {

    suspend fun register(request: RegisterRequest): Flow<Result<RegisterResponse, IError>>

    suspend fun login(request: LoginRequest): Flow<Result<LoginResponse, IError>>
}
