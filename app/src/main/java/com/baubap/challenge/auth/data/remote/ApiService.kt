package com.baubap.challenge.auth.data.remote

import com.baubap.challenge.auth.data.remote.dto.LoginRequestDto
import com.baubap.challenge.auth.data.remote.dto.LoginResponseDto
import com.baubap.challenge.auth.data.remote.dto.RegisterRequestDto
import com.baubap.challenge.auth.data.remote.dto.RegisterResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/register")
    suspend fun register(@Body request: RegisterRequestDto): Response<RegisterResponseDto>

    @POST("api/login")
    suspend fun login(@Body request: LoginRequestDto): Response<LoginResponseDto>
}
