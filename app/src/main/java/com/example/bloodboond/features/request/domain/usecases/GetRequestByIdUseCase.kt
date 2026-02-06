package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class GetRequestByIdUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(id: Int): Result<Request> {
        return try {
            val request = repository.getRequestById(id)
            if (request == null) Result.failure(Exception("Solicitud no encontrada"))
            else Result.success(request)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}