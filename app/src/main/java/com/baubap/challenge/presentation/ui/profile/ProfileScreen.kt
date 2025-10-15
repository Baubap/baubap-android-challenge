package com.baubap.challenge.presentation.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.baubap.challenge.R
import com.baubap.challenge.presentation.viewmodel.AuthViewModel
import com.tech.design_system.button.BauPrimaryButton
import com.tech.design_system.card.BauInfoCard
import com.tech.design_system.text.BauScreenTitle
import org.orbitmvi.orbit.compose.collectAsState

/**
 * Composable for the Profile screen.
 *
 * Displays the current user's information and provides a button to log out.
 */
@Composable
fun ProfileScreen(
    viewModel: AuthViewModel = hiltViewModel(),
    onLogout: () -> Unit
) {
    val state by viewModel.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BauScreenTitle(stringResource(R.string.profile_title))

        state.user?.let { user ->
            BauInfoCard(title = stringResource(R.string.profile_user_info)) {
                Text("Email: ${user.email}")
                Text("Token: ${user.token.take(20)}...")
                user.id?.let { id -> Text("ID: $id") }
            }
        }

        BauPrimaryButton(text = stringResource(R.string.close_session), onClick = onLogout, modifier = Modifier.fillMaxWidth())
    }
}
