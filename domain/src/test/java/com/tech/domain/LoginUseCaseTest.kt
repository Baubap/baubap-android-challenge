package com.tech.domain

import app.cash.turbine.test
import com.tech.core.remote.NetworkResult
import com.tech.domain.model.User
import com.tech.domain.repository.AuthRepository
import com.tech.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginUseCaseTest {

    private val fakeUser = User(email = "test@mail.com", token = "12345")

    private val fakeRepository = object : AuthRepository {
        override fun login(email: String, password: String): Flow<NetworkResult<User>> {
            return flowOf(NetworkResult.Success(fakeUser))
        }

        override fun register(email: String, password: String): Flow<NetworkResult<User>> {
            return flowOf(NetworkResult.Error("Should not be called"))
        }
    }

    @Test
    fun `invoke returns success when repository returns success`() = runTest {
        // Arrange
        val useCase = LoginUseCase(fakeRepository)

        // Act & Assert
        useCase("test@mail.com", "password").test {
            val result = awaitItem()
            assert(result is NetworkResult.Success)
            assertEquals(fakeUser, (result as NetworkResult.Success).data)
            awaitComplete()
        }
    }
}