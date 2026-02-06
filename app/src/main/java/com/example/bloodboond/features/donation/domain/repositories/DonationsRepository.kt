package com.example.bloodboond.features.donation.domain.repositories

import com.example.bloodboond.features.donation.domain.entities.Donation

interface DonationsRepository {
    suspend fun getAllDonations(): List<Donation>
    suspend fun getDonationById(id: Int): Donation?
    suspend fun createDonation(donation: Donation): Int
    suspend fun updateDonation(donation: Donation): Boolean
    suspend fun deleteDonation(id: Int): Boolean
}