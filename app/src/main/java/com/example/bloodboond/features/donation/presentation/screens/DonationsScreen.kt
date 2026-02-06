package com.example.bloodboond.features.donation.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModel
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModelFactory

@Composable
fun DonationsScreen(
    factory: DonationsViewModelFactory
) {
    val viewModel: DonationsViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadAllDonations()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(bottom = 16.dp))
        }

        uiState.error?.let { errorMessage ->
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        LazyColumn {
            items(uiState.donations) { donation ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable { viewModel.loadDonationById(donation.id) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Donante: ${donation.donante}")
                        Text("Paciente: ${donation.pacienteNombre}")
                        Text("Estado: ${donation.estado}")
                    }
                }
            }
        }
    }
}
