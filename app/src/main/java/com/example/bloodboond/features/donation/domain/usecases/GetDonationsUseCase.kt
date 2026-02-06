package com.example.bloodboond.features.donation.domain.usecases

import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class GetDonationsUseCase(
    private val repository: DonationsRepository
) {
    suspend operator fun invoke(): Result<List<Donation>> {
        return try {
            val donations = repository.getAllDonations()
            if (donations.isEmpty()) {
                Result.failure(Exception("No se encontraron donaciones"))
            } else {
                Result.success(donations)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}