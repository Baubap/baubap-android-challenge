package com.baubap.challenge.auth.domain.model

data class User(
    val id: Int? = null,
    val email: String,
    val token: String
)