package com.example.bloodboond.core.di

import android.content.Context
import com.example.bloodboond.BuildConfig
import com.example.bloodboond.core.network.ApiService
import com.example.bloodboond.core.network.AuthInterceptor // Importa tu nuevo interceptor
import com.example.bloodboond.core.util.TokenManager    // Importa tu nuevo TokenManager
import com.example.bloodboond.features.auth.data.repositories.AuthRepositoryImpl
import com.example.bloodboond.features.auth.domain.repositories.AuthRepository
import com.example.bloodboond.features.donation.data.repositories.DonationsRepositoryImpl
import com.example.bloodboond.features.donation.domain.repositories.DonationsRepository
import com.example.bloodboond.features.request.data.repositories.RequestsRepositoryImpl
import com.example.bloodboond.features.request.domain.repositories.RequestsRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    val tokenManager = TokenManager(context)
    private val okHttpClient: OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(tokenManager))
        .build()
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }

    val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(apiService, tokenManager)
    }

    val requestsRepository: RequestsRepository by lazy {
        RequestsRepositoryImpl(apiService)
    }
    val donationsRepository: DonationsRepository by lazy {
        DonationsRepositoryImpl(apiService)
    }
}