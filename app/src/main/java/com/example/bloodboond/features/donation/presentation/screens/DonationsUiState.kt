package com.example.bloodboond.features.donation.presentation.screens

import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.presentation.models.DonationUiModel
import com.example.bloodboond.features.request.domain.entities.Request


data class DonationsUiState(
    val isLoading: Boolean = false,
    val donations: List<Donation> = emptyList(),
    val selectedDonation: Donation? = null,
    val requests: List<Request> = emptyList(),
    val donationsUi: List<DonationUiModel> = emptyList(),
    val error: String? = null
)