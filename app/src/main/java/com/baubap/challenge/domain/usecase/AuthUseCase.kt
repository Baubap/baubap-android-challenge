package com.baubap.challenge.domain.usecase

import com.baubap.challenge.domain.utils.Result
import com.baubap.challenge.domain.repository.IAuthRepository
import com.baubap.challenge.domain.model.error.IError
import com.baubap.challenge.domain.model.login.LoginRequest
import com.baubap.challenge.domain.model.login.LoginResponse
import com.baubap.challenge.domain.model.register.RegisterRequest
import com.baubap.challenge.domain.model.register.RegisterResponse
import dagger.hilt.android.scopes.ViewModelScoped
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

@ViewModelScoped
class AuthUseCase @Inject constructor(val authRepository: IAuthRepository) {

    suspend fun register(request: RegisterRequest): Flow<Result<RegisterResponse, IError>> {
        return authRepository.register(request)
    }

    suspend fun login(request: LoginRequest): Flow<Result<LoginResponse, IError>> {
        return authRepository.login(request)
    }
}