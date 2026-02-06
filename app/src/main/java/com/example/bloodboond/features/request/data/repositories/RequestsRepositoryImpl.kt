package com.example.bloodboond.features.request.data.repositories

import com.example.bloodboond.core.network.ApiService
import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository

class RequestsRepositoryImpl(
    private val api: ApiService
) : RequestsRepository {

    override suspend fun getAllRequests(): List<Request> {
        return api.getAllRequests().map { it.toDomain() }
    }

    override suspend fun getRequestById(id: Int): Request? {
        return api.getRequestById(id)?.toDomain()
    }

    override suspend fun createRequest(request: Request): Int {
        return api.createRequest(request.toDto()).requestId
    }

    override suspend fun updateRequest(request: Request): Boolean {
        return api.updateRequest(request.id, request).success
    }

    override suspend fun deleteRequest(id: Int): Boolean {
        return api.deleteRequest(id).success
    }

    private fun com.example.bloodboond.features.request.data.datasources.remote.model.RequestResponse.toDomain(): Request {
        return Request(
            id = this.id,
            pacienteNombre = this.pacienteNombre,
            tipoSangre = this.tipoSangre,
            hospitalUbicacion = this.hospitalUbicacion,
            unidadesRequeridas = this.unidadesRequeridas,
            estado = this.estado,
            creadoPor = this.creadoPor
        )
    }

    private fun Request.toDto(): Request {
        return this
    }
}
