package com.example.bloodboond.features.donation.data.repositories

import com.example.bloodboond.core.network.ApiService
import com.example.bloodboond.features.donation.data.datasources.remote.mapper.toDomain
import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository

class DonationsRepositoryImpl(
    private val api: ApiService
) : DonationsRepository {

    override suspend fun getAllDonations(): List<Donation> {
        return api.getAllDonations().map { dto ->
            dto.toDomain()
        }
    }

    override suspend fun getDonationById(id: Int): Donation? {
        return api.getDonationById(id)?.toDomain()
    }

    override suspend fun createDonation(donation: Donation): Int {
        return api.createDonation(donation).donationId
    }

    override suspend fun updateDonation(donation: Donation): Boolean {
        api.updateDonation(donation.id, donation)
        return true
    }

    override suspend fun deleteDonation(id: Int): Boolean {
        api.deleteDonation(id)
        return true
    }
}