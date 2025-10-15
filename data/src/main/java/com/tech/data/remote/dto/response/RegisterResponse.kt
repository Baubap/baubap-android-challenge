package com.tech.data.remote.dto.response

import kotlinx.serialization.Serializable
@Serializable
data class RegisterResponse(
    val id: Int,
    val token: String
)