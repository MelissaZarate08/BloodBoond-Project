package com.example.bloodboond.features.donation.domain.usecases

import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class UpdateDonationUseCase(
    private val repository: DonationsRepository
) {
    suspend operator fun invoke(donation: Donation): Result<Boolean> {
        return try {
            val updated = repository.updateDonation(donation)
            if (!updated) Result.failure(Exception("No se pudo actualizar la donación"))
            else Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}