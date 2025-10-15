package com.baubap.challenge.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tech.core.remote.NetworkResult
import com.tech.domain.model.User
import com.tech.domain.usecase.LoginUseCase
import com.tech.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

data class AuthState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val errorMessage: String? = null,
)

sealed class AuthSideEffect {
    object NavigateToHome : AuthSideEffect()
    data class ShowError(val message: String) : AuthSideEffect()
}

/**
 * ViewModel for handling authentication logic.
 *
 * Manages login, registration, and logout actions.
 * Maintains UI state through [AuthState] and emits one-time events via [AuthSideEffect].
 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase
) : ViewModel(), ContainerHost<AuthState, AuthSideEffect> {

    override val container = container<AuthState, AuthSideEffect>(AuthState())

    fun login(email: String, password: String) = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }

        loginUseCase(email, password)
            .flowOn(Dispatchers.IO)
            .onEach { result ->
                when(result) {
                    is NetworkResult.Success -> {
                        reduce { state.copy(isLoading = false, user = result.data, errorMessage = null) }
                        postSideEffect(AuthSideEffect.NavigateToHome)
                    }
                    is NetworkResult.Error -> {
                        reduce { state.copy(isLoading = false, errorMessage = result.message) }
                        postSideEffect(AuthSideEffect.ShowError(result.message))
                    }
                    is NetworkResult.Loading -> {
                        reduce { state.copy(isLoading = true) }
                    }
                }
            }.launchIn(viewModelScope)
    }

    fun register(email: String, password: String) = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }

        registerUseCase(email, password)
            .flowOn(Dispatchers.IO)
            .onEach { result ->
                when(result) {
                    is NetworkResult.Success -> {
                        reduce { state.copy(isLoading = false, user = result.data, errorMessage = null) }
                        postSideEffect(AuthSideEffect.NavigateToHome)
                    }
                    is NetworkResult.Error -> {
                        reduce { state.copy(isLoading = false, errorMessage = result.message) }
                        postSideEffect(AuthSideEffect.ShowError(result.message))
                    }
                    is NetworkResult.Loading -> {
                        reduce { state.copy(isLoading = true) }
                    }
                }
            }.launchIn(viewModelScope)
    }

    fun clearError() = intent {
        reduce { state.copy(errorMessage = null) }
    }

    fun logout() = intent {
        reduce { state.copy(user = null, errorMessage = null) }
    }
}
