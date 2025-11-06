package com.baubap.challenge.di

import com.baubap.challenge.auth.presentation.login.LoginViewModel
import com.baubap.challenge.auth.presentation.register.RegisterViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel { RegisterViewModel(get(), get(), get()) }
    viewModel { LoginViewModel(get(), get(), get()) }
}
