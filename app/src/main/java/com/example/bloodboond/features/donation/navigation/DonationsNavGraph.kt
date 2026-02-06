package com.example.bloodboond.features.donation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.bloodboond.core.navigation.FeatureNavGraph
import com.example.bloodboond.core.navigation.NavigationRoutes
import com.example.bloodboond.features.donation.di.DonationsModule
import com.example.bloodboond.features.donation.presentation.screens.ListDonationScreen

class DonationsNavGraph(
    private val donationsModule: DonationsModule
) : FeatureNavGraph {

    override fun registerGraph(navGraphBuilder: NavGraphBuilder, navController: NavHostController) {
        navGraphBuilder.composable(NavigationRoutes.DONATIONS_LIST) {
            ListDonationScreen(
                factory = donationsModule.provideDonationsViewModelFactory(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}