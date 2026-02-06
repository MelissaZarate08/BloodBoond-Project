package com.example.bloodboond.features.auth.data.datasources.remote.model

data class RegisterResponse(
    val id: Int,
    val nombre: String,
    val email: String,
    val tipoSangre: String,
    val telefono: String,
    val token: String? = null
)

data class LoginResponse(
    val id: Int,
    val nombre: String,
    val email: String,
    val tipoSangre: String,
    val telefono: String,
    val token: String
)