package com.example.bloodboond.features.request.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.bloodboond.core.navigation.FeatureNavGraph
import com.example.bloodboond.core.navigation.NavigationRoutes
import com.example.bloodboond.features.request.di.RequestsModule
import com.example.bloodboond.features.request.presentation.screens.HomeRequestScreen

class RequestsNavGraph(
    private val requestsModule: RequestsModule
) : FeatureNavGraph {

    override fun registerGraph(navGraphBuilder: NavGraphBuilder, navController: NavHostController) {
        navGraphBuilder.composable(NavigationRoutes.HOME_REQUEST) {
            HomeRequestScreen(
                userName = "Usuario",
                factory = requestsModule.provideRequestsViewModelFactory(),
                onNavigateToDonate = {
                    navController.navigate(NavigationRoutes.DONATIONS_LIST)
                }
            )
        }
    }
}