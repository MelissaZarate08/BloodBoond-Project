package com.example.bloodboond.features.auth.domain.entities

data class User(
    val id: Int,
    val nombre: String? = null,
    val email: String? = null,
    val tipoSangre: String? = null,
    val telefono: String? = null,
    val token: String? = null
)