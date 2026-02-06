package com.example.bloodboond.features.request.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.bloodboond.features.donation.domain.usecases.CreateDonationUseCase
import com.example.bloodboond.features.request.domain.usecases.CreateRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.DeleteRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.DonateToRequestUseCase
import com.example.bloodboond.features.request.domain.usecases.GetRequestByIdUseCase
import com.example.bloodboond.features.request.domain.usecases.GetRequestsUseCase
import com.example.bloodboond.features.request.domain.usecases.UpdateRequestUseCase

class RequestsViewModelFactory(
    private val getRequestsUseCase: GetRequestsUseCase,
    private val getRequestByIdUseCase: GetRequestByIdUseCase,
    private val createRequestUseCase: CreateRequestUseCase,
    private val updateRequestUseCase: UpdateRequestUseCase,
    private val deleteRequestUseCase: DeleteRequestUseCase,
    private val donateToRequestUseCase: DonateToRequestUseCase,
    private val createDonationUseCase: CreateDonationUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RequestsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RequestsViewModel(
                getRequestsUseCase,
                getRequestByIdUseCase,
                createRequestUseCase,
                updateRequestUseCase,
                deleteRequestUseCase,
                donateToRequestUseCase,
                createDonationUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}