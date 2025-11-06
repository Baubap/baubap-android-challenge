package com.baubap.challenge.di

import com.baubap.challenge.auth.domain.usecase.LoginUseCase
import com.baubap.challenge.auth.domain.usecase.LogoutUseCase
import com.baubap.challenge.auth.domain.usecase.RegisterUseCase
import com.baubap.challenge.auth.domain.validator.EmailValidator
import com.baubap.challenge.auth.domain.validator.PasswordValidator
import org.koin.dsl.module

val domainModule = module {
    // Validators
    factory { EmailValidator() }
    factory { PasswordValidator() }

    // Use Cases
    factory { RegisterUseCase(get()) }
    factory { LoginUseCase(get()) }
    factory { LogoutUseCase() }
}
