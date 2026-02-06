package com.example.bloodboond.features.donation.domain.entities

data class Donation(
    val id: Int,
    val requestId: Int,
    val userId: Int,
    val estado: String,
    val cantidad: Int,
    val createdAt: String,
    val donante: String? = null,
    val pacienteNombre: String? = null,
    val tipoSangre: String? = null
)