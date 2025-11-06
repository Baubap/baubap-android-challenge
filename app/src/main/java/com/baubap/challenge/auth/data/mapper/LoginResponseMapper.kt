package com.baubap.challenge.auth.data.mapper

import com.baubap.challenge.auth.data.remote.dto.LoginResponseDto
import com.baubap.challenge.auth.domain.model.User

class LoginResponseMapper {
    fun toUser(dto: LoginResponseDto, email: String): User {
        return User(
            id = null,
            email = email,
            token = dto.token
        )
    }
}
