package com.example.bloodboond.features.request.data.datasources.remote.model

data class RequestResponse(
    val id: Int,
    val pacienteNombre: String,
    val tipoSangre: String,
    val hospitalUbicacion: String,
    val unidadesRequeridas: Int,
    val estado: String,
    val creadoPor: Int
)

data class CreateRequestResponse(
    val requestId: Int
)

data class UpdateDeleteResponse(
    val success: Boolean
)