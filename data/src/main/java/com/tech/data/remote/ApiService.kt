package com.tech.data.remote

import com.tech.data.remote.dto.request.LoginRequest
import com.tech.data.remote.dto.request.RegisterRequest
import com.tech.data.remote.dto.response.LoginResponse
import com.tech.data.remote.dto.response.RegisterResponse
import com.tech.data.remote.dto.response.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("api/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/users")
    suspend fun getUsers(): Response<UserResponse>

}