package com.example.bloodboond.features.request.domain.usecases

import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class DonateToRequestUseCase(
    private val repository: RequestsRepository
) {
    // Ahora recibimos la Request COMPLETA, no solo el ID
    suspend operator fun invoke(request: Request, amount: Int): Result<Unit> {
        return try {
            // 1. Hacemos el cálculo matemático aquí (Lógica de Negocio)
            val nuevasUnidades = (request.unidadesRequeridas - amount).coerceAtLeast(0)
            val nuevoEstado = if (nuevasUnidades == 0) "Cubierta" else request.estado

            // 2. Creamos la copia actualizada del objeto
            val requestActualizada = request.copy(
                unidadesRequeridas = nuevasUnidades,
                estado = nuevoEstado
            )

            // 3. Llamamos al endpoint estándar de ACTUALIZAR (PUT) que SÍ existe en tu backend
            val exito = repository.updateRequest(requestActualizada)

            if (exito) Result.success(Unit) else Result.failure(Exception("Error al actualizar"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}