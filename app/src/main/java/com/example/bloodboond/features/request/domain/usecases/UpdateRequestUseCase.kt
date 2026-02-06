package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class UpdateRequestUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(request: Request): Result<Boolean> {
        return try {
            val updated = repository.updateRequest(request)
            if (!updated) Result.failure(Exception("No se pudo actualizar la solicitud"))
            else Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}