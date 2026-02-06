package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class CreateRequestUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(request: Request): Result<Int> {
        return try {
            val id = repository.createRequest(request)
            Result.success(id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}