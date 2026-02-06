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
import com.example.bloodboond.core.navigation.NavigationWrapper
import com.example.bloodboond.core.ui.theme.BloodboondTheme
import com.example.bloodboond.features.auth.di.AuthModule
import com.example.bloodboond.features.auth.navigation.AuthNavGraph
import com.example.bloodboond.features.donation.di.DonationsModule
import com.example.bloodboond.features.donation.navigation.DonationsNavGraph
import com.example.bloodboond.features.request.di.RequestsModule
import com.example.bloodboond.features.request.navigation.RequestsNavGraph

class MainActivity : ComponentActivity() {

    private val appContainer by lazy { AppContainer(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val authModule = AuthModule(appContainer)
        val requestsModule = RequestsModule(appContainer)
        val donationsModule = DonationsModule(appContainer)

        val navGraphs = listOf(
            AuthNavGraph(authModule),
            RequestsNavGraph(requestsModule),
            DonationsNavGraph(donationsModule)
        )

        setContent {
            BloodboondTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavigationWrapper(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        navGraphs = navGraphs
                    )
                }
            }
        }
    }
}