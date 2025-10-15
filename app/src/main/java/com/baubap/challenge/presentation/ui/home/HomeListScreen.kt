package com.baubap.challenge.presentation.ui.home

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.baubap.challenge.R
import com.baubap.challenge.presentation.viewmodel.HomeSideEffect
import com.baubap.challenge.presentation.viewmodel.HomeViewModel
import com.tech.design_system.image.BauAvatar
import com.tech.design_system.text.BauScreenTitle
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect


/**
 * Screen that displays a list of users obtained from the ViewModel.
 * Uses LazyColumn to render each user in a Card with an avatar on the right side.
 */
@Composable
fun HomeListScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.collectAsState()
    val context = LocalContext.current

    // Handle side effects such as showing errors
    viewModel.collectSideEffect { sideEffect ->
        when (sideEffect) {
            is HomeSideEffect.ShowError -> {
                Toast.makeText(context, sideEffect.message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Load users when the screen is first displayed
    LaunchedEffect(Unit) {
        viewModel.loadUsers()
    }

    LazyColumn {
        // Screen title
        item {
            BauScreenTitle(stringResource(R.string.home_screen_list_title))
        }

        // User list items
        items(state.users) { user ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("ID: ${user.id}")
                        Text("Email: ${user.email}")
                        Text("Name: ${user.fullName}")
                    }

                    // Avatar on the right using the Design System
                    BauAvatar(
                        imageUrl = user.avatar ?: "",
                        contentDescription = "Avatar of ${user.fullName}"
                    )
                }
            }
        }
    }
}





