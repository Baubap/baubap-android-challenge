package com.baubap.challenge.auth.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class User(
    val id: Int? = null,
    val email: String,
    val token: String
) : Parcelable