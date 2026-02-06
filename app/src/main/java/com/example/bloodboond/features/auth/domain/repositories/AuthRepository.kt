package com.example.bloodboond.features.auth.domain.repositories

import com.example.bloodboond.features.auth.domain.entities.LoginRequest
import com.example.bloodboond.features.auth.domain.entities.RegisterRequest
import com.example.bloodboond.features.auth.domain.entities.User

interface AuthRepository {
    suspend fun register(registerRequest: RegisterRequest): User
    suspend fun login(loginRequest: LoginRequest): User
}