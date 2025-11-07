package com.baubap.challenge.di

import com.baubap.challenge.auth.data.mapper.LoginResponseMapper
import com.baubap.challenge.auth.data.mapper.RegisterResponseMapper
import com.baubap.challenge.auth.data.remote.ApiKeyInterceptor
import com.baubap.challenge.auth.data.remote.ApiService
import com.baubap.challenge.auth.data.remote.RemoteAuthDataSource
import com.baubap.challenge.auth.data.repository.AuthRepositoryImpl
import com.baubap.challenge.auth.domain.repository.AuthRepository
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

val dataModule = module {
    // OkHttp Client
    single {
        val apiKeyInterceptor = ApiKeyInterceptor()
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        OkHttpClient.Builder()
            .addInterceptor(apiKeyInterceptor)
            .addInterceptor(loggingInterceptor)
            .build()
    }

    // Retrofit
    single {
        Retrofit.Builder()
            .baseUrl("https://reqres.in/")
            .client(get())
            .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    // ApiService
    single<ApiService> {
        get<Retrofit>().create(ApiService::class.java)
    }

    // Remote Data Source
    single { RemoteAuthDataSource(get()) }

    // Mappers
    single { RegisterResponseMapper() }
    single { LoginResponseMapper() }

    // Repository
    single<AuthRepository> {
        AuthRepositoryImpl(
            remoteAuthDataSource = get(),
            registerResponseMapper = get(),
            loginResponseMapper = get()
        )
    }
}
