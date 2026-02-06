package com.example.bloodboond.features.auth.data.repositories

import com.example.bloodboond.core.network.ApiService
import com.example.bloodboond.core.util.TokenManager // 1. Importamos el gestor de tokens
import com.example.bloodboond.features.auth.domain.entities.LoginRequest
import com.example.bloodboond.features.auth.domain.entities.RegisterRequest
import com.example.bloodboond.features.auth.domain.entities.User
import com.example.bloodboond.features.auth.domain.repositories.AuthRepository

class AuthRepositoryImpl(
    private val api: ApiService,
    private val tokenManager: TokenManager
) : AuthRepository {

    override suspend fun register(registerRequest: RegisterRequest): User {
        val response = api.register(registerRequest)

        response.token?.let { token ->
            tokenManager.saveToken(token)
        }

        return User(
            id = response.id,
            nombre = response.nombre,
            email = response.email,
            tipoSangre = response.tipoSangre,
            telefono = response.telefono,
            token = response.token
        )
    }

    override suspend fun login(loginRequest: LoginRequest): User {
        val response = api.login(loginRequest)

        response.token?.let { token ->
            tokenManager.saveToken(token)
        }

        return User(
            id = response.id,
            nombre = response.nombre,
            email = response.email,
            tipoSangre = response.tipoSangre,
            telefono = response.telefono,
            token = response.token
        )
    }
}