package com.baubap.challenge.auth.domain.repository

import com.baubap.challenge.auth.domain.model.AuthCredentials
import com.baubap.challenge.auth.domain.model.AuthResult
import com.baubap.challenge.auth.domain.model.User

interface AuthRepository {
    suspend fun register(credentials: AuthCredentials): AuthResult<User>
    suspend fun login(credentials: AuthCredentials): AuthResult<User>
}