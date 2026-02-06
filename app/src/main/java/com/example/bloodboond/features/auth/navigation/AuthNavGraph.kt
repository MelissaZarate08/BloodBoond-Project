package com.example.bloodboond.features.auth.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.bloodboond.core.navigation.FeatureNavGraph
import com.example.bloodboond.core.navigation.NavigationRoutes
import com.example.bloodboond.features.auth.di.AuthModule
import com.example.bloodboond.features.auth.presentation.screens.AuthScreen
import com.example.bloodboond.features.auth.presentation.screens.LoginScreen

class AuthNavGraph(
    private val authModule: AuthModule
) : FeatureNavGraph {

    override fun registerGraph(navGraphBuilder: NavGraphBuilder, navController: NavHostController) {
        navGraphBuilder.composable(NavigationRoutes.LOGIN) {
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

        navGraphBuilder.composable(NavigationRoutes.AUTH) {
            AuthScreen(
                factory = authModule.provideAuthViewModelFactory(),
                onRegisterSuccess = {
                    navController.popBackStack()
                }
            )
        }
    }
}