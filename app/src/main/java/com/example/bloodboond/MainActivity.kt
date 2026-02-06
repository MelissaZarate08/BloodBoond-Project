package com.example.bloodboond

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.bloodboond.core.di.AppContainer
import com.example.bloodboond.core.navigation.AppNavigation
import com.example.bloodboond.core.ui.theme.BloodboondTheme
import com.example.bloodboond.features.auth.di.AuthModule
import com.example.bloodboond.features.donation.di.DonationsModule
import com.example.bloodboond.features.request.di.RequestsModule

class MainActivity : ComponentActivity() {

    private val appContainer by lazy { AppContainer(this) } //

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BloodboondTheme {
                val authModule = AuthModule(appContainer)
                val requestsModule = RequestsModule(appContainer)
                val donationsModule = DonationsModule(appContainer)

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        authModule = authModule,
                        requestsModule = requestsModule,
                        donationsModule = donationsModule
                    )
                }
            }
        }
    }
}
