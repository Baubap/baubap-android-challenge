package com.baubap.challenge.presentation.ui.register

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
 * Composable for the Profile screen.
 *
 * Displays the user's register form
 */
@Composable
fun RegisterScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToHome: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var email by remember { mutableStateOf("eve.holt@reqres.in") }
    var password by remember { mutableStateOf("pistol") }
    var confirmPassword by remember { mutableStateOf("pistol") }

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
        BauScreenTitle(stringResource(R.string.register_title))

        BauEmailField(value = email, onValueChange = { email = it }, error = state.errorMessage)
        BauPasswordField(
            value = password,
            onValueChange = { password = it },
            label = stringResource(R.string.password),
            enabled = !state.isLoading
        )

        BauPasswordField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = stringResource(R.string.confirm_password),
            enabled = !state.isLoading,
            errorMessage = if (password != confirmPassword) stringResource(R.string.password_no_match) else null
        )

        BauPrimaryButton(
            text = if (state.isLoading) stringResource(R.string.action_register) else stringResource(R.string.action_do_register),
            onClick = { if (password == confirmPassword) viewModel.register(email, password) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            enabled = !state.isLoading && email.isNotBlank() && password.isNotBlank() && confirmPassword.isNotBlank() && password == confirmPassword,
            loading = state.isLoading
        )

        BauTextButtonLink(
            text = stringResource(R.string.have_an_account),
            onClick = onNavigateToLogin,
            enabled = !state.isLoading
        )
    }
}

