package com.example.bloodboond.features.donation.presentation.models

import com.example.bloodboond.features.donation.domain.entities.Donation

data class DonationUiModel(
    val donation: Donation,
    val unidadesRequeridas: Int,
    val cantidad: Int = donation.cantidad
)