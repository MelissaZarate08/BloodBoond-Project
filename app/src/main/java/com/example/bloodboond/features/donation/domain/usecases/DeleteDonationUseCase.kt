package com.example.bloodboond.features.donation.domain.usecases

import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class DeleteDonationUseCase(
    private val repository: DonationsRepository
) {
    suspend operator fun invoke(id: Int): Result<Boolean> {
        return try {
            val deleted = repository.deleteDonation(id)
            if (!deleted) Result.failure(Exception("No se pudo eliminar la donación"))
            else Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}