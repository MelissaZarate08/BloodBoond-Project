package com.example.bloodboond.features.request.domain.repositories

import com.example.bloodboond.features.request.domain.entities.Request

interface RequestsRepository {
    suspend fun getAllRequests(): List<Request>
    suspend fun getRequestById(id: Int): Request?
    suspend fun createRequest(request: Request): Int
    suspend fun updateRequest(request: Request): Boolean
    suspend fun deleteRequest(id: Int): Boolean

}