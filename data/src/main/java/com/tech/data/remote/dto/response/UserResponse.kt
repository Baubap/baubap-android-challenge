package com.tech.data.remote.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    @SerialName("data") var data: List<UserDTO> = listOf(),
    )


@Serializable
data class UserDTO(
    @SerialName("id") var id: Int?    = null,
    @SerialName("email") var email: String? = null,
    @SerialName("first_name") var firstName: String? = null,
    @SerialName("last_name") var lastName: String? = null,
    @SerialName("avatar") var avatar: String? = null
)


