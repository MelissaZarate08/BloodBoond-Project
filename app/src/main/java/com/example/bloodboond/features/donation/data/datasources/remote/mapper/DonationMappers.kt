package com.example.bloodboond.features.donation.data.datasources.remote.mapper

import com.example.bloodboond.features.donation.data.datasources.remote.model.DonationResponse
import com.example.bloodboond.features.donation.domain.entities.Donation

fun DonationResponse.toDomain(): Donation {
    return Donation(
        id = id,
        requestId = requestId,
        userId = userId,
        estado = estado,
        createdAt = createdAt,
        donante = donante,
        cantidad = cantidad ?: 1,
        pacienteNombre = pacienteNombre,
        tipoSangre = tipoSangre
    )
}