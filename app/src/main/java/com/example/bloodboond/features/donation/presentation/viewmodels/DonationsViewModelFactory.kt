package com.example.bloodboond.features.donation.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.bloodboond.features.donation.domain.usecases.CreateDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.DeleteDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationByIdUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationsUseCase
import com.example.bloodboond.features.donation.domain.usecases.UpdateDonationUseCase
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class DonationsViewModelFactory(
    private val getDonationsUseCase: GetDonationsUseCase,
    private val getDonationByIdUseCase: GetDonationByIdUseCase,
    private val createDonationUseCase: CreateDonationUseCase,
    private val updateDonationUseCase: UpdateDonationUseCase,
    private val deleteDonationUseCase: DeleteDonationUseCase,
    private val requestRepository: RequestsRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DonationsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DonationsViewModel(
                getDonationsUseCase,
                getDonationByIdUseCase,
                createDonationUseCase,
                updateDonationUseCase,
                deleteDonationUseCase,
                requestRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}