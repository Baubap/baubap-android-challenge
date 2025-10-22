package com.baubap.challenge.domain.model.error

import com.baubap.challenge.domain.model.error.IError

sealed interface DataError : IError {
    enum class RegisterError : DataError {
        INVALID_DATA,
        INCORRECT_CREDENTIALS,
        ACCESS_DENIED,
        API_ERROR,
        API_NOT_FOUND,
        UNKNOWN,
        CONNECTION_ERROR,
        TIME_OUT_ERROR
    }

    enum class LoginError : DataError {
        INVALID_DATA,
        INCORRECT_CREDENTIALS,
        ACCESS_DENIED,
        API_ERROR,
        API_NOT_FOUND,
        UNKNOWN,
        CONNECTION_ERROR,
        TIME_OUT_ERROR
    }
}