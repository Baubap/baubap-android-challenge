package com.baubap.challenge.auth.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponseDto(
    val error: String
)
