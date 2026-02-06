package com.example.bloodboond.features.request.presentation.screens

import com.example.bloodboond.features.request.domain.entities.Request


data class RequestsUiState(
    val isLoading: Boolean = false,
    val requests: List<Request> = emptyList(),
    val selectedRequest: Request? = null,
    val error: String? = null
)