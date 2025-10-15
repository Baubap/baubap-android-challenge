package com.tech.data.remote.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String
)