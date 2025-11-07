package com.baubap.challenge.auth.presentation.register

import androidx.lifecycle.ViewModel
import com.baubap.challenge.auth.domain.exception.AuthException
import com.baubap.challenge.auth.domain.model.AuthResult
import com.baubap.challenge.auth.domain.model.User
import com.baubap.challenge.auth.domain.usecase.RegisterUseCase
import com.baubap.challenge.auth.domain.validator.EmailValidator
import com.baubap.challenge.auth.domain.validator.PasswordValidator
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container

data class RegisterState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val errorMessage: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null
)

sealed class RegisterSideEffect {
    data class NavigateToHome(val user: User) : RegisterSideEffect()
    data class ShowError(val message: String) : RegisterSideEffect()
}

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase,
    private val emailValidator: EmailValidator,
    private val passwordValidator: PasswordValidator
) : ViewModel(), ContainerHost<RegisterState, RegisterSideEffect> {

    override val container = container<RegisterState, RegisterSideEffect>(RegisterState())

    fun register(email: String, password: String, confirmPassword: String) = intent {
        // Clear previous errors
        reduce {
            state.copy(
                emailError = null,
                passwordError = null,
                confirmPasswordError = null,
                errorMessage = null
            )
        }

        // Validate inputs
        val emailError = emailValidator.getErrorMessage(email)
        val passwordError = passwordValidator.getErrorMessage(password)
        val confirmPasswordError = passwordValidator.getPasswordMatchErrorMessage(password, confirmPassword)

        if (emailError != null || passwordError != null || confirmPasswordError != null) {
            reduce {
                state.copy(
                    emailError = emailError,
                    passwordError = passwordError,
                    confirmPasswordError = confirmPasswordError
                )
            }
            return@intent
        }

        // Proceed with registration
        reduce { state.copy(isLoading = true) }

        when (val result = registerUseCase(email, password)) {
            is AuthResult.Success -> {
                reduce {
                    state.copy(
                        isLoading = false,
                        user = result.data,
                        errorMessage = null
                    )
                }
                postSideEffect(RegisterSideEffect.NavigateToHome(result.data))
            }
            is AuthResult.Error -> {
                val errorMessage = when (val exception = result.exception) {
                    is AuthException.InvalidCredentialsException -> exception.message
                    is AuthException.NetworkException -> exception.message
                    is AuthException.ServerException -> exception.message
                    is AuthException.ValidationException -> exception.message
                    is AuthException.UnknownException -> exception.message
                    else -> "Registration failed. Please try again."
                }
                reduce {
                    state.copy(
                        isLoading = false,
                        errorMessage = errorMessage
                    )
                }
                postSideEffect(RegisterSideEffect.ShowError(errorMessage ?: "Registration failed"))
            }
        }
    }

    fun clearError() = intent {
        reduce { state.copy(errorMessage = null) }
    }
}
