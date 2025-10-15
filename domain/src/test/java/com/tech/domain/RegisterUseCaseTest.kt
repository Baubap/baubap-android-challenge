package com.tech.domain

import app.cash.turbine.test
import com.tech.core.remote.NetworkResult
import com.tech.domain.model.User
import com.tech.domain.repository.AuthRepository
import com.tech.domain.usecase.RegisterUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class RegisterUseCaseTest {

    private val fakeUser = User(id = 1, email = "new@mail.com", token = "abc123")

    private val fakeRepository = object : AuthRepository {
        override fun login(email: String, password: String): Flow<NetworkResult<User>> {
            return flowOf(NetworkResult.Error("Should not be called"))
        }

        override fun register(email: String, password: String): Flow<NetworkResult<User>> {
            return flowOf(NetworkResult.Success(fakeUser))
        }
    }

    @Test
    fun `invoke returns success when repository emits success`() = runTest {
        val useCase = RegisterUseCase(fakeRepository)

        useCase("new@mail.com", "password").test {
            val result = awaitItem()
            assert(result is NetworkResult.Success)
            assertEquals(fakeUser, (result as NetworkResult.Success).data)
            awaitComplete()
        }
    }
}