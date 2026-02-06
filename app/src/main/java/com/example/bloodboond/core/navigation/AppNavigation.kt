package com.example.bloodboond.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.bloodboond.features.auth.di.AuthModule
import com.example.bloodboond.features.auth.presentation.screens.AuthScreen
import com.example.bloodboond.features.auth.presentation.screens.LoginScreen
import com.example.bloodboond.features.donation.di.DonationsModule
import com.example.bloodboond.features.donation.presentation.screens.DonationsScreen
import com.example.bloodboond.features.donation.presentation.screens.ListDonationScreen
import com.example.bloodboond.features.request.di.RequestsModule
import com.example.bloodboond.features.request.presentation.screens.HomeRequestScreen
import com.example.bloodboond.features.request.presentation.screens.RequestsScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    authModule: AuthModule,
    requestsModule: RequestsModule,
    donationsModule: DonationsModule
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavigationRoutes.LOGIN,
        modifier = modifier
    ) {
        composable(NavigationRoutes.LOGIN) {
            LoginScreen(
                factory = authModule.provideAuthViewModelFactory(),
                onLoginSuccess = {
                    navController.navigate(NavigationRoutes.HOME_REQUEST) {
                        popUpTo(NavigationRoutes.LOGIN) { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(NavigationRoutes.AUTH)
                }
            )
        }

        composable(NavigationRoutes.AUTH) {
            AuthScreen(
                factory = authModule.provideAuthViewModelFactory(),
                onRegisterSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable(NavigationRoutes.HOME_REQUEST) {
            HomeRequestScreen(
                userName = "Usuario",
                factory = requestsModule.provideRequestsViewModelFactory(),
                onNavigateToDonate = { navController.navigate(NavigationRoutes.DONATIONS) }
            )
        }

        composable(NavigationRoutes.REQUESTS) {
            RequestsScreen(
                factory = requestsModule.provideRequestsViewModelFactory()
            )
        }

        composable(NavigationRoutes.DONATIONS) {
            DonationsScreen(
                factory = donationsModule.provideDonationsViewModelFactory()
            )
        }
        composable(NavigationRoutes.DONATIONS) {
            ListDonationScreen(
                factory = donationsModule.provideDonationsViewModelFactory(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}