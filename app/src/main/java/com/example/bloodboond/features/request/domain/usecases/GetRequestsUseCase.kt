package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class GetRequestsUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(): Result<List<Request>> {
        return try {
            val requests = repository.getAllRequests()

            val activeRequests = requests.filter {
                it.unidadesRequeridas > 0 &&
                        it.estado != "Cubierta"
            }

            if (activeRequests.isEmpty()) {
                Result.failure(Exception("No hay solicitudes activas"))
            } else {
                Result.success(activeRequests)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}