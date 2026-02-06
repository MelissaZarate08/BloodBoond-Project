package com.example.bloodboond.features.donation.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bloodboond.features.donation.presentation.components.DonationCard
import com.example.bloodboond.features.donation.presentation.models.DonationUiModel
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModel
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeDonationScreen(
    userName: String?,
    factory: DonationsViewModelFactory,
    onNavigateToView: () -> Unit,
    onNavigateToAdd: () -> Unit,
    onNavigateToDonate: () -> Unit
) {
    val viewModel: DonationsViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BloodBoond") },
                actions = {
                    IconButton(onClick = onNavigateToView) {
                        Icon(Icons.Default.List, contentDescription = "Ver Donaciones")
                    }
                    IconButton(onClick = onNavigateToAdd) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar Donación")
                    }
                    IconButton(onClick = onNavigateToDonate) {
                        Icon(Icons.Default.Favorite, contentDescription = "Hacer Donación")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "¡Bienvenido!", style = MaterialTheme.typography.titleMedium)
            Text(
                text = userName ?: "Usuario",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Donaciones Recientes",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            when {
                uiState.isLoading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                uiState.error != null -> {
                    Text(text = uiState.error!!, color = MaterialTheme.colorScheme.error)
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp), // Aumenté un poco el espacio
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(uiState.donations) { donation ->

                            // CORRECCIÓN: Adaptamos el objeto Donation al DonationUiModel que pide la tarjeta
                            val donationUi = DonationUiModel(
                                donation = donation,
                                unidadesRequeridas = 0, // No es crítico en el Home
                                cantidad = donation.cantidad
                            )

                            DonationCard(
                                donationUi = donationUi,
                                // Pasamos lambdas vacías porque en el Home no solemos editar/borrar directamente
                                onDelete = { /* No action in Home */ },
                                onEditClick = { /* No action in Home */ }
                            )
                        }
                    }
                }
            }
        }
    }
}