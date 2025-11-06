package com.baubap.challenge.auth.data.mapper

import com.baubap.challenge.auth.data.remote.dto.RegisterResponseDto
import com.baubap.challenge.auth.domain.model.User

class RegisterResponseMapper {
    fun toUser(dto: RegisterResponseDto, email: String): User {
        return User(
            id = dto.id,
            email = email,
            token = dto.token
        )
    }
}
