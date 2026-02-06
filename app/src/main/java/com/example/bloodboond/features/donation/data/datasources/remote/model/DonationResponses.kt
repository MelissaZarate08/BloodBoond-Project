package com.example.bloodboond.features.donation.data.datasources.remote.model

data class DonationResponse(
    val id: Int,
    val requestId: Int,
    val userId: Int,
    val estado: String,
    val createdAt: String,
    val donante: String,
    val pacienteNombre: String,
    val tipoSangre: String,
    val cantidad: Int?
)

data class CreateDonationResponse(
    val donationId: Int
)

data class UpdateDeleteResponse(
    val success: Boolean
)