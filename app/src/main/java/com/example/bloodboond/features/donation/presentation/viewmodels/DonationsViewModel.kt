package com.example.bloodboond.features.donation.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.domain.usecases.CreateDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.DeleteDonationUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationByIdUseCase
import com.example.bloodboond.features.donation.domain.usecases.GetDonationsUseCase
import com.example.bloodboond.features.donation.domain.usecases.UpdateDonationUseCase
import com.example.bloodboond.features.donation.presentation.models.DonationUiModel
import com.example.bloodboond.features.donation.presentation.screens.DonationsUiState
import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DonationsViewModel(
    private val getDonationsUseCase: GetDonationsUseCase,
    private val getDonationByIdUseCase: GetDonationByIdUseCase,
    private val createDonationUseCase: CreateDonationUseCase,
    private val updateDonationUseCase: UpdateDonationUseCase,
    private val deleteDonationUseCase: DeleteDonationUseCase,
    private val requestRepository: RequestsRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DonationsUiState())
    val uiState = _uiState.asStateFlow()

    fun loadAllDonations() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val donationsResult = getDonationsUseCase()
                donationsResult.fold(
                    onSuccess = { donations ->
                        val requests = requestRepository.getAllRequests()

                        val donationsUi = mapDonationsWithRequests(donations, requests)

                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                donations = donations,
                                donationsUi = donationsUi,
                                error = null
                            )
                        }
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
    suspend fun loadAllRequestsForUi(): List<Request> {
        return requestRepository.getAllRequests()
    }


    fun loadDonationById(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = getDonationByIdUseCase(id)
                result.fold(
                    onSuccess = { donation ->
                        _uiState.update { it.copy(isLoading = false, selectedDonation = donation, error = null) }
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
    fun mapDonationsWithRequests(
        donations: List<Donation>,
        requests: List<Request>
    ): List<DonationUiModel> {
        return donations.mapNotNull { donation ->
            val request = requests.find { it.id == donation.requestId }
            if (request != null) {
                val unidadesRestantes = request.unidadesRequeridas - donation.cantidad
                DonationUiModel(
                    donation = donation,
                    unidadesRequeridas = unidadesRestantes.coerceAtLeast(0), // no ir negativo
                    cantidad = donation.cantidad
                )
            } else null
        }
    }


    fun createDonation(donation: Donation) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = createDonationUseCase(donation)
                result.fold(
                    onSuccess = {
                        loadAllDonations()
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun updateDonation(donation: Donation) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = updateDonationUseCase(donation)
                result.fold(
                    onSuccess = {
                        loadAllDonations()
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun deleteDonation(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                val result = deleteDonationUseCase(id)
                result.fold(
                    onSuccess = {
                        loadAllDonations()
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(isLoading = false, error = e.message) }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}
