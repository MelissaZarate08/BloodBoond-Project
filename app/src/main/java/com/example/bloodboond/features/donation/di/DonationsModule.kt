package com.example.bloodboond.features.donation.di

import com.example.bloodboond.core.di.AppContainer
import com.example.bloodboond.features.donation.domain.usecases.CreateDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.DeleteDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationByIdUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationsUseCase
import com.example.bloodboond.features.donation.domain.usecases.UpdateDonationUseCase
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModelFactory

class DonationsModule(
    private val appContainer: AppContainer
) {

    private fun provideGetDonationsUseCase() = GetDonationsUseCase(appContainer.donationsRepository)
    private fun provideGetDonationByIdUseCase() =
        GetDonationByIdUseCase(appContainer.donationsRepository)
    private fun provideCreateDonationUseCase() =
        CreateDonationUseCase(appContainer.donationsRepository)
    private fun provideUpdateDonationUseCase() =
        UpdateDonationUseCase(appContainer.donationsRepository)
    private fun provideDeleteDonationUseCase() =
        DeleteDonationUseCase(appContainer.donationsRepository)

    fun provideDonationsViewModelFactory(): DonationsViewModelFactory {
        return DonationsViewModelFactory(
            getDonationsUseCase = provideGetDonationsUseCase(),
            getDonationByIdUseCase = provideGetDonationByIdUseCase(),
            createDonationUseCase = provideCreateDonationUseCase(),
            updateDonationUseCase = provideUpdateDonationUseCase(),
            deleteDonationUseCase = provideDeleteDonationUseCase(),
            requestRepository = appContainer.requestsRepository
        )
    }
}