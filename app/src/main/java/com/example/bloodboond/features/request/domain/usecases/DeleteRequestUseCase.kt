package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class DeleteRequestUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(id: Int): Result<Boolean> {
        return try {
            val deleted = repository.deleteRequest(id)
            if (!deleted) Result.failure(Exception("No se pudo eliminar la solicitud"))
            else Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}