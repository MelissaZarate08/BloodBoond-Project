package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class GetRequestsUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(): Result<List<Request>> {
        return try {
            val requests = repository.getAllRequests()
            if (requests.isEmpty()) {
                Result.failure(Exception("No se encontraron solicitudes"))
            } else {
                Result.success(requests)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}