package com.tech.domain

import com.tech.data.remote.dto.response.LoginResponse
import com.tech.data.remote.dto.response.RegisterResponse
import com.tech.domain.mapper.toDomain
import com.tech.domain.model.User
import org.junit.Assert.assertEquals
import org.junit.Test

class MapperTest {

    @Test
    fun `RegisterResponse maps correctly to User`() {
        val response = RegisterResponse(id = 5, token = "abc123")
        val result = response.toDomain("test@mail.com")

        val expected = User(id = 5, email = "test@mail.com", token = "abc123")
        assertEquals(expected, result)
    }

    @Test
    fun `LoginResponse maps correctly to User`() {
        val response = LoginResponse(token = "xyz789")
        val result = response.toDomain("login@mail.com")

        val expected = User(id = null, email = "login@mail.com", token = "xyz789")
        assertEquals(expected, result)
    }
}