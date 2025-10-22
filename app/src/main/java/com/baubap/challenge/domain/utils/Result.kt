package com.baubap.challenge.domain.utils

import com.baubap.challenge.domain.model.error.IError

sealed interface Result<out D, out E : IError> {
    data class Success<out D, out E : IError>(val data: D) : Result<D, E>
    data class Error<out D, out E : IError>(val error: E) : Result<D, E>
}
