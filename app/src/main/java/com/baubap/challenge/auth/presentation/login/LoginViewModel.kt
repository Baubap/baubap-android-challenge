package com.baubap.challenge.auth.presentation.login

import androidx.lifecycle.ViewModel
import com.baubap.challenge.auth.domain.exception.AuthException
import com.baubap.challenge.auth.domain.model.AuthResult
import com.baubap.challenge.auth.domain.model.User
import com.baubap.challenge.auth.domain.usecase.LoginUseCase
import com.baubap.challenge.auth.domain.validator.EmailValidator
import com.baubap.challenge.auth.domain.validator.PasswordValidator
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container

data class LoginState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val errorMessage: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null
)

sealed class LoginSideEffect {
    data class NavigateToHome(val user: User) : LoginSideEffect()
    data class ShowError(val message: String) : LoginSideEffect()
}

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val emailValidator: EmailValidator,
    private val passwordValidator: PasswordValidator
) : ViewModel(), ContainerHost<LoginState, LoginSideEffect> {

    override val container = container<LoginState, LoginSideEffect>(LoginState())

    fun login(email: String, password: String) = intent {
        // Clear previous errors
        reduce {
            state.copy(
                emailError = null,
                passwordError = null,
                errorMessage = null
            )
        }

        // Validate inputs
        val emailError = emailValidator.getErrorMessage(email)
        val passwordError = passwordValidator.getErrorMessage(password)

        if (emailError != null || passwordError != null) {
            reduce {
                state.copy(
                    emailError = emailError,
                    passwordError = passwordError
                )
            }
            return@intent
        }

        // Proceed with login
        reduce { state.copy(isLoading = true) }

        when (val result = loginUseCase(email, password)) {
            is AuthResult.Success -> {
                reduce {
                    state.copy(
                        isLoading = false,
                        user = result.data,
                        errorMessage = null
                    )
                }
                postSideEffect(LoginSideEffect.NavigateToHome(result.data))
            }
            is AuthResult.Error -> {
                val errorMessage = when (val exception = result.exception) {
                    is AuthException.InvalidCredentialsException -> exception.message
                    is AuthException.NetworkException -> exception.message
                    is AuthException.ServerException -> exception.message
                    is AuthException.ValidationException -> exception.message
                    is AuthException.UnknownException -> exception.message
                    else -> "Login failed. Please try again."
                }
                reduce {
                    state.copy(
                        isLoading = false,
                        errorMessage = errorMessage
                    )
                }
                postSideEffect(LoginSideEffect.ShowError(errorMessage ?: "Login failed"))
            }
        }
    }

    fun clearError() = intent {
        reduce { state.copy(errorMessage = null) }
    }
}
