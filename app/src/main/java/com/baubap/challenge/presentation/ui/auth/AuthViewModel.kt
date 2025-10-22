package com.baubap.challenge.presentation.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.baubap.challenge.domain.model.User
import com.baubap.challenge.domain.usecase.AuthUseCase
import com.baubap.challenge.domain.model.error.DataError
import com.baubap.challenge.domain.model.login.LoginRequest
import com.baubap.challenge.domain.model.register.RegisterRequest
import com.baubap.challenge.domain.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authUseCase: AuthUseCase
) : ViewModel(), ContainerHost<AuthState, AuthSideEffect> {

    override val container = container<AuthState, AuthSideEffect>(AuthState())

    fun login(email: String, password: String) = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            val flowResult = withContext(Dispatchers.IO) {
                authUseCase.login(request = LoginRequest(email, password))
            }
            flowResult.collect { result ->
                when (result) {
                    is Result.Success -> {
                        reduce {
                            state.copy(
                                isLoading = false,
                                user = User(
                                    token = result.data.token,
                                    email = email
                                ),
                                errorMessage = null
                            )
                        }
                        postSideEffect(AuthSideEffect.NavigateToHome)
                    }

                    is Result.Error -> {
                        val errorMessage = result.error as DataError.LoginError
                        reduce {
                            state.copy(
                                isLoading = false,
                                errorMessage = errorMessage
                            )
                        }
                        postSideEffect(AuthSideEffect.ShowError(errorMessage))
                    }
                }
            }
        }
    }

    fun register(email: String, password: String) = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            val flowResult = withContext(Dispatchers.IO) {
                authUseCase.register(request = RegisterRequest(email, password))
            }
            flowResult.collect { result ->
                when (result) {
                    is Result.Success -> {
                        reduce {
                            state.copy(
                                isLoading = false,
                                user = User(
                                    id = result.data.id,
                                    token = result.data.token,
                                    email = email
                                ),
                                errorMessage = null
                            )
                        }
                        postSideEffect(AuthSideEffect.NavigateToHome)
                    }

                        is Result.Error -> {
                            val errorMessage = result.error as DataError.RegisterError
                            reduce {
                                state.copy(
                                    isLoading = false,
                                    errorMessage = errorMessage
                                )
                            }
                            postSideEffect(AuthSideEffect.ShowError(errorMessage))
                        }
                    }
                }
        }
    }

    fun clearError() = intent {
        reduce { state.copy(errorMessage = null) }
    }

    fun logout() = intent {
        reduce { state.copy(user = null, errorMessage = null) }
    }
}
