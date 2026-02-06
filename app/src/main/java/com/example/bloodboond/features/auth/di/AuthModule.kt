package com.example.bloodboond.features.auth.di

import com.example.bloodboond.core.di.AppContainer
import com.example.bloodboond.features.auth.domain.usecases.AuthUseCase
import com.example.bloodboond.features.auth.presentation.viewmodels.AuthViewModelFactory

class AuthModule(
    private val appContainer: AppContainer
) {

    private fun provideAuthUseCase() = AuthUseCase(appContainer.authRepository)

    fun provideAuthViewModelFactory(): AuthViewModelFactory {
        return AuthViewModelFactory(
            authUseCase = provideAuthUseCase()
        )
    }
}
