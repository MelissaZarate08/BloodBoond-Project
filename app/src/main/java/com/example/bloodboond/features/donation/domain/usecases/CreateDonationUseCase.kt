package com.example.bloodboond.features.donation.domain.usecases

import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class CreateDonationUseCase(
    private val repository: DonationsRepository
) {
    suspend operator fun invoke(donation: Donation): Result<Int> {
        return try {
            val id = repository.createDonation(donation)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}