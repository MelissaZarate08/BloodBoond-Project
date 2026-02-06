package com.example.bloodboond.features.donation.domain.usecases

import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class GetDonationByIdUseCase(
    private val repository: DonationsRepository
) {
    suspend operator fun invoke(id: Int): Result<Donation> {
        return try {
            val donation = repository.getDonationById(id)
            if (donation == null) Result.failure(Exception("Donación no encontrada"))
            else Result.success(donation)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}