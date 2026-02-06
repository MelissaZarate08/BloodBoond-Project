package com.example.bloodboond.features.auth.domain.entities
import com.google.gson.annotations.SerializedName
data class RegisterRequest(
    val nombre: String,
    val email: String,
    val password: String,

    @SerializedName("tipoSangre")
    val tipoSangre: String,
    val telefono: String
)