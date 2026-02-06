package com.example.bloodboond.core.network

import com.example.bloodboond.features.auth.data.datasources.remote.model.LoginResponse
import com.example.bloodboond.features.auth.data.datasources.remote.model.RegisterResponse
import com.example.bloodboond.features.auth.domain.entities.LoginRequest
import com.example.bloodboond.features.auth.domain.entities.RegisterRequest
import com.example.bloodboond.features.donation.data.datasources.remote.model.CreateDonationResponse
import com.example.bloodboond.features.donation.data.datasources.remote.model.DonationResponse
import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.request.data.datasources.remote.model.CreateRequestResponse
import com.example.bloodboond.features.request.data.datasources.remote.model.RequestResponse
import com.example.bloodboond.features.request.domain.entities.Request
import com.example.bloodboond.features.request.data.datasources.remote.model.UpdateDeleteResponse as RequestUpdateDeleteResponse
import com.example.bloodboond.features.donation.data.datasources.remote.model.UpdateDeleteResponse as DonationUpdateDeleteResponse

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path


interface ApiService {
    @POST("api/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): RegisterResponse

    @POST("api/auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): LoginResponse
    @GET("api/requests")
    suspend fun getAllRequests(): List<RequestResponse>

    @PUT("api/requests/{id}")
    suspend fun updateRequest(
        @Path("id") id: Int,
        @Body request: Request
    ): RequestUpdateDeleteResponse
    @GET("api/requests/{id}")
    suspend fun getRequestById(@Path("id") id: Int): RequestResponse?

    @POST("api/requests")
    suspend fun createRequest(@Body request: Request): CreateRequestResponse

    @PUT("api/requests/{id}")
    suspend fun updateRequest(@Body request: Request): RequestUpdateDeleteResponse

    @DELETE("api/requests/{id}")
    suspend fun deleteRequest(@Path("id") id: Int): RequestUpdateDeleteResponse

    @GET("api/donations")
    suspend fun getAllDonations(): List<DonationResponse>

    @GET("api/donations/{id}")
    suspend fun getDonationById(@Path("id") id: Int): DonationResponse?

    @POST("api/donations")
    suspend fun createDonation(@Body donation: Donation): CreateDonationResponse

    @PUT("api/donations/{id}")
    suspend fun updateDonation(
        @Path("id") id: Int,
        @Body donation: Donation
    ): DonationUpdateDeleteResponse

    @DELETE("api/donations/{id}")
    suspend fun deleteDonation(@Path("id") id: Int): DonationUpdateDeleteResponse
}