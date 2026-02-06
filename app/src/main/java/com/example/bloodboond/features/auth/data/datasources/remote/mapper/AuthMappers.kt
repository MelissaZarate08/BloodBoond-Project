package com.example.bloodboond.features.auth.data.datasources.remote.mapper

import com.example.bloodboond.features.auth.data.datasources.remote.model.LoginResponse
import com.example.bloodboond.features.auth.data.datasources.remote.model.RegisterResponse
import com.example.bloodboond.features.auth.domain.entities.User

fun RegisterResponse.toDomain(): User {
    return User(
        id = id,
        nombre = nombre,
        email = email,
        tipoSangre = tipoSangre,
        telefono = telefono,
        token = token
    )
}

fun LoginResponse.toDomain(): User {
    return User(
        id = id,
        nombre = nombre,
        email = email,
        tipoSangre = tipoSangre,
        telefono = telefono,
        token = token
    )
}