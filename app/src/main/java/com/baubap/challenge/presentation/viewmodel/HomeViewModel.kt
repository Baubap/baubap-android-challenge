package com.baubap.challenge.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tech.core.remote.NetworkResult
import com.tech.domain.model.UserListed
import com.tech.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import org.orbitmvi.orbit.ContainerHost
import org.orbitmvi.orbit.viewmodel.container
import javax.inject.Inject

data class HomeState(
    val isLoading: Boolean = false,
    val users: List<UserListed> = emptyList(),
    val errorMessage: String? = null
)

sealed class HomeSideEffect {
    data class ShowError(val message: String) : HomeSideEffect()
}

/**
 * ViewModel for handling the home screen logic.
 *
 * Responsible for loading the list of users and managing UI state through [HomeState].
 * Emits one-time events such as error messages via [HomeSideEffect].
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel(), ContainerHost<HomeState, HomeSideEffect> {

    override val container = container<HomeState, HomeSideEffect>(HomeState())

    fun loadUsers() = intent {
        reduce { state.copy(isLoading = true, errorMessage = null) }

        getUsersUseCase()
            .flowOn(Dispatchers.IO)
            .onEach { result ->
                when(result) {
                    is NetworkResult.Success -> {
                        reduce { state.copy(isLoading = false, users = result.data) }
                    }
                    is NetworkResult.Error -> {
                        reduce { state.copy(isLoading = false, errorMessage = result.message ?: "Unknown error") }
                        postSideEffect(HomeSideEffect.ShowError(result.message ?: "Unknown error"))
                    }
                    is NetworkResult.Loading -> {
                        reduce { state.copy(isLoading = true) }
                    }
                }
            }
            .launchIn(viewModelScope)
    }
}
