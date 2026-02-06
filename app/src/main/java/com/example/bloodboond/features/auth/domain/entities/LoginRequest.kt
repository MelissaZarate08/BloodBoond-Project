package com.example.bloodboond.features.auth.domain.entities

data class LoginRequest(
    val email: String,
    val password: String
)