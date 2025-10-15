package com.tech.domain.di

import com.tech.data.remote.ApiService
import com.tech.domain.repository.AuthRepository
import com.tech.domain.repository.AuthRepositoryImpl
import com.tech.domain.usecase.GetUsersUseCase
import com.tech.domain.usecase.LoginUseCase
import com.tech.domain.usecase.RegisterUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


// Dagger Hilt module for the domain layer
@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    // Provides a singleton instance of LoginUseCase
    // Injects AuthRepository as a dependency
    @Provides
    @Singleton
    fun provideLoginUseCase(authRepository: AuthRepository): LoginUseCase {
        return LoginUseCase(authRepository)
    }

    // Provides a singleton instance of RegisterUseCase
    // Injects AuthRepository as a dependency
    @Provides
    @Singleton
    fun provideRegisterUseCase(authRepository: AuthRepository): RegisterUseCase {
        return RegisterUseCase(authRepository)
    }

    // Provides a singleton instance of GetUsersUseCase
    // Injects AuthRepository as a dependency
    @Provides
    @Singleton
    fun provideGetUsersUseCase(authRepository: AuthRepository): GetUsersUseCase {
        return GetUsersUseCase(authRepository)
    }

    // Provides a singleton instance of AuthRepository
    // Injects ApiService as a dependency and returns the implementation
    @Provides
    @Singleton
    fun provideAuthRepository(
        apiService: ApiService
    ): AuthRepository = AuthRepositoryImpl(apiService)
}
