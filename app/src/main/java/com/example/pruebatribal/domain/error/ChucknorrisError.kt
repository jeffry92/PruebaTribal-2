package com.example.pruebatribal.domain.error

sealed class ChucknorrisError: Exception() {
    data object Network : ChucknorrisError()
    data class Http(val code: Int) : ChucknorrisError()
    data object Unknomn : ChucknorrisError()
}