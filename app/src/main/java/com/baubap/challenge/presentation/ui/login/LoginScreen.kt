package com.baubap.challenge.presentation.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.baubap.challenge.R
import com.baubap.challenge.presentation.viewmodel.AuthSideEffect
import com.baubap.challenge.presentation.viewmodel.AuthViewModel
import com.tech.design_system.button.BauPrimaryButton
import com.tech.design_system.button.BauTextButtonLink
import com.tech.design_system.text.BauScreenTitle
import com.tech.design_system.textField.BauEmailField
import com.tech.design_system.textField.BauPasswordField
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect

/**
 * Composable for the Login screen.
 *
 * Handles user input for email and password, displays errors, and triggers login via AuthViewModel.
 * Also provides navigation to the Register screen.
 */
@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val state by viewModel.collectAsState()

    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            is AuthSideEffect.NavigateToHome -> onNavigateToHome()
            else -> {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BauScreenTitle(stringResource(R.string.login_screen_list_title))

        BauEmailField(
            value = email,
            onValueChange = { email = it; if (state.errorMessage != null) viewModel.clearError() },
            error = state.errorMessage
        )
        BauPasswordField(
            value = password,
            onValueChange = { password = it; if (state.errorMessage != null) viewModel.clearError() },
            label = stringResource(R.string.password),
            enabled = !state.isLoading,
            errorMessage = state.errorMessage
        )

        BauPrimaryButton(
            text = if (state.isLoading) stringResource(R.string.login_action_init_session) else stringResource(R.string.login_screen_list_title),
            onClick = { viewModel.login(email, password) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            enabled = !state.isLoading && email.isNotBlank() && password.isNotBlank(),
            loading = state.isLoading
        )

        BauTextButtonLink(
            text = stringResource(R.string.login_no_account),
            onClick = onNavigateToRegister,
            enabled = !state.isLoading
        )
    }
}

