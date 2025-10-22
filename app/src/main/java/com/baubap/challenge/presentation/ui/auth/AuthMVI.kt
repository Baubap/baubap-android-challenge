package com.baubap.challenge.presentation.ui.auth

import com.baubap.challenge.domain.model.User
import com.baubap.challenge.domain.model.error.DataError

data class AuthState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val errorMessage: DataError? = null,
)

sealed class AuthSideEffect {
    object NavigateToHome : AuthSideEffect()
    data class ShowError(val error: DataError) : AuthSideEffect()
}




