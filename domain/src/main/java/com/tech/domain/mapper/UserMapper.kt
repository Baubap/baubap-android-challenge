package com.tech.domain.mapper

import com.tech.data.remote.dto.response.LoginResponse
import com.tech.data.remote.dto.response.RegisterResponse
import com.tech.data.remote.dto.response.UserDTO
import com.tech.domain.model.User
import com.tech.domain.model.UserListed


// Extension function to convert a RegisterResponse DTO to a domain User model
// The email is passed separately because it might not come directly from the response
fun RegisterResponse.toDomain(email: String): User {
    return User(
        id = id,
        email = email,
        token = token
    )
}

// Extension function to convert a LoginResponse DTO to a domain User model
// ID is set to null because it might not be returned on login
fun LoginResponse.toDomain(email: String): User {
    return User(
        id = null,
        email = email,
        token = token
    )
}

// Extension function to convert a UserDTO to a UserListed domain model
// Combines firstName and lastName into a fullName
fun UserDTO.toDomain(): UserListed {
    return UserListed(
        id = id,
        email = email,
        fullName = "$firstName $lastName",
        avatar = avatar
    )
}

