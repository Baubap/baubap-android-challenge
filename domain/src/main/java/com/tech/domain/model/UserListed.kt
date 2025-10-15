package com.tech.domain.model


// Domain model representing a user on a custom list in the app
 data class UserListed(
    var id: Int?    = null,
    var email: String? = null,
    var fullName: String? = null,
    var avatar: String? = null
)