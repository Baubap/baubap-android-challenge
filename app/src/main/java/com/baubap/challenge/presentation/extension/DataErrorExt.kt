package com.baubap.challenge.presentation.extension

import com.baubap.challenge.domain.model.error.DataError

fun DataError.RegisterError.toErrorMessage(): String {
    return when (this) {
        DataError.RegisterError.INVALID_DATA -> "Error de registro: Email ya registrado o datos inválidos."
        DataError.RegisterError.INCORRECT_CREDENTIALS -> "Error de registro: Credenciales incorrectas."
        DataError.RegisterError.ACCESS_DENIED -> "Error de registro: Acceso denegado. Verifica tu API key."
        DataError.RegisterError.API_ERROR -> "Error del servidor. Intenta más tarde."
        DataError.RegisterError.API_NOT_FOUND -> "Error de registro: Servicio no encontrado."
        DataError.RegisterError.UNKNOWN -> "Error de registro desconocido."
        DataError.RegisterError.CONNECTION_ERROR -> "Error de conexión: Verifica tu conexión a internet."
        DataError.RegisterError.TIME_OUT_ERROR -> "Error de conexión: Tiempo de espera agotado."
    }
}

fun DataError.LoginError.toErrorMessage(): String {
    return when (this) {
        DataError.LoginError.INVALID_DATA -> "Error de login: Datos inválidos. Verifica email y contraseña."
        DataError.LoginError.INCORRECT_CREDENTIALS -> "Error de login: Credenciales incorrectas."
        DataError.LoginError.ACCESS_DENIED -> "Error de login: Acceso denegado. Verifica tu API key."
        DataError.LoginError.API_ERROR -> "Error de login: Servicio no encontrado."
        DataError.LoginError.API_NOT_FOUND -> "Error del servidor. Intenta más tarde."
        DataError.LoginError.UNKNOWN -> "Error de login desconocido."
        DataError.LoginError.CONNECTION_ERROR -> "Error de conexión: Verifica tu conexión a internet."
        DataError.LoginError.TIME_OUT_ERROR -> "Error de conexión: Tiempo de espera agotado."
    }
}
