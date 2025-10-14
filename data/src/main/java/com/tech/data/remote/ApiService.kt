package com.tech.data.remote

import com.tech.data.remote.model.request.LoginRequest
import com.tech.data.remote.model.request.RegisterRequest
import com.tech.data.remote.model.response.LoginResponse
import com.tech.data.remote.model.response.RegisterResponse
import okhttp3.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

}