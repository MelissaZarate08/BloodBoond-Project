package com.example.bloodboond.features.request.domain.entities

data class Request(
    val id: Int,
    val pacienteNombre: String? = null,
    val tipoSangre: String? = null,
    val hospitalUbicacion: String? = null,
    val unidadesRequeridas: Int,
    val estado: String? = null,
    val creadoPor: Int
)