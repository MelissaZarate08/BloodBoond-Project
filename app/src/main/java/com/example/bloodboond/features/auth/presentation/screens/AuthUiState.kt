package com.example.bloodboond.features.auth.presentation.screens

import com.example.bloodboond.features.auth.domain.entities.User

data class AuthUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
