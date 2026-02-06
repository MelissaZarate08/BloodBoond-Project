package com.example.bloodboond.features.donation.domain.mappers

import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.request.domain.entities.Request

fun Request.toDonation(): Donation {
    return Donation(
        id = 0,
        requestId = this.id,
        userId = 0,
        estado = "Pendiente",
        pacienteNombre = this.pacienteNombre,
        tipoSangre = this.tipoSangre,
        cantidad = this.unidadesRequeridas,
        createdAt = "",
        donante = null
    )
}