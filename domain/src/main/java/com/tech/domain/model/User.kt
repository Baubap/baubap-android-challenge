package com.tech.domain.model

// Domain model representing a user in the app
data class User(
    val id: Int? = null,
    val email: String,
    val token: String
)