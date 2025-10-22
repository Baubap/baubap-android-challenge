package com.baubap.challenge.presentation.ui.auth

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.baubap.challenge.R
import com.baubap.challenge.domain.model.error.DataError
import com.baubap.challenge.presentation.extension.toErrorMessage
import com.baubap.challenge.presentation.theme.BaubapChallengeTheme
import com.baubap.challenge.presentation.ui.component.EmailTextField
import com.baubap.challenge.presentation.ui.component.PasswordTextField
import com.baubap.challenge.presentation.ui.component.PrimaryButton
import com.baubap.challenge.presentation.ui.component.SecondaryButton
import com.baubap.challenge.presentation.ui.component.TitleText
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: AuthViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val snackBarHostState = remember { SnackbarHostState() }
    val state by viewModel.collectAsState()

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            is AuthSideEffect.NavigateToHome -> {
                onNavigateToHome()
            }

            is AuthSideEffect.ShowError -> {
                snackBarHostState.showSnackbar(
                    message = (sideEffect.error as DataError.LoginError).toErrorMessage()
                )
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    shape = SnackbarDefaults.shape,
                    containerColor = SnackbarDefaults.color.copy(alpha = 0.9f),
                    contentColor = SnackbarDefaults.contentColor
                )
            }
        }
    ) { _ ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            TitleText(value = stringResource(R.string.login))

            EmailTextField(
                value = email,
                onValueChange = {
                    email = it
                    if (state.errorMessage != null) {
                        viewModel.clearError()
                    }
                },
                label = stringResource(R.string.email),
                enabled = !state.isLoading
            )

            PasswordTextField(
                value = password,
                onValueChange = {
                    password = it
                    if (state.errorMessage != null) {
                        viewModel.clearError()
                    }
                },
                label = stringResource(R.string.password),
                enabled = !state.isLoading
            )

            PrimaryButton(
                onClick = {
                    viewModel.login(email, password)
                },
                enabled = !state.isLoading && email.isNotBlank() && password.isNotBlank(),
                isLoading = state.isLoading,
                label = stringResource(R.string.login),
                loadingLabel = stringResource(R.string.login_loading)
            )

            SecondaryButton(
                onClick = onNavigateToRegister,
                enabled = !state.isLoading,
                label = stringResource(R.string.login_registration)
            )
        }
    }
}

@Preview
@Composable
fun LoginScreenPreview() {
    val viewModel = hiltViewModel<AuthViewModel>()
    BaubapChallengeTheme {
        LoginScreen(
            onNavigateToRegister = {},
            onNavigateToHome = {},
            viewModel
        )
    }
}