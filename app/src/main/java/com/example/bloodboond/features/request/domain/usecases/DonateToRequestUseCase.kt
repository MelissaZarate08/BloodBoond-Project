package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class DonateToRequestUseCase(
    private val repository: RequestsRepository
) {
    suspend operator fun invoke(request: Request, amount: Int): Result<Unit> {
        return try {
            val nuevasUnidades = (request.unidadesRequeridas - amount).coerceAtLeast(0)
            val nuevoEstado = if (nuevasUnidades == 0) "Cubierta" else request.estado

            val requestActualizada = request.copy(
                unidadesRequeridas = nuevasUnidades,
                estado = nuevoEstado
            )

            val exito = repository.updateRequest(requestActualizada)

            if (exito) Result.success(Unit) else Result.failure(Exception("Error al actualizar"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}