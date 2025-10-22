package com.baubap.challenge.data.di

import com.baubap.challenge.data.repository.AuthRepositoryImpl
import com.baubap.challenge.domain.repository.IAuthRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class BaubapAbstractDataModule {

    @Singleton
    @Binds
    abstract fun provideAuthRepositoryImpl(
        authRepositoryImpl: AuthRepositoryImpl
    ): IAuthRepository
}
