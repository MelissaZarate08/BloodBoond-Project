package com.example.bloodboond.features.request.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bloodboond.features.donation.domain.usecases.CreateDonationUseCase
import com.example.bloodboond.features.donation.domain.entities.Donation // <--- Asegúrate de tener el Mapper creado
import com.example.bloodboond.features.donation.domain.mappers.toDonation
import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.usecases.*
import com.example.bloodboond.features.request.presentation.screens.RequestsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RequestsViewModel(
    private val getRequestsUseCase: GetRequestsUseCase,
    private val getRequestByIdUseCase: GetRequestByIdUseCase,
    private val createRequestUseCase: CreateRequestUseCase,
    private val updateRequestUseCase: UpdateRequestUseCase,
    private val deleteRequestUseCase: DeleteRequestUseCase,
    private val donateToRequestUseCase: DonateToRequestUseCase,
    private val createDonationUseCase: CreateDonationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RequestsUiState())
    val uiState = _uiState.asStateFlow()

    fun loadAllRequests() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                getRequestsUseCase().fold(
                    onSuccess = { requests ->
                        _uiState.update { it.copy(isLoading = false, requests = requests, error = null) }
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

    fun loadRequestById(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                getRequestByIdUseCase(id).fold(
                    onSuccess = { request ->
                        _uiState.update { it.copy(isLoading = false, selectedRequest = request, error = null) }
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

    fun donateToRequest(request: Request, cantidadADonar: Int) {
        _uiState.update { state ->
            val updatedRequests = state.requests.map { r ->
                if (r.id == request.id) {
                    r.copy(unidadesRequeridas = r.unidadesRequeridas - cantidadADonar)
                } else r
            }
            state.copy(requests = updatedRequests)
        }

        viewModelScope.launch {
            try {
                val nuevaDonacion = request.toDonation().copy(cantidad = cantidadADonar)
                createDonationUseCase(nuevaDonacion).fold(
                    onSuccess = {
                        donateToRequestUseCase(request, cantidadADonar).fold(
                            onSuccess = {
                                loadAllRequests()
                            },
                            onFailure = { e ->
                                _uiState.update { it.copy(error = "Error actualizando solicitud: ${e.message}") }
                            }
                        )
                    },
                    onFailure = { e ->
                        _uiState.update { it.copy(error = "Error registrando donación: ${e.message}") }
                    }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun createRequest(request: Request) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                createRequestUseCase(request).fold(
                    onSuccess = { loadAllRequests() },
                    onFailure = { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun updateRequest(request: Request) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                updateRequestUseCase(request).fold(
                    onSuccess = { loadAllRequests() },
                    onFailure = { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }

    fun deleteRequest(id: Int) {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            try {
                deleteRequestUseCase(id).fold(
                    onSuccess = { loadAllRequests() },
                    onFailure = { e -> _uiState.update { it.copy(isLoading = false, error = e.message) } }
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
}