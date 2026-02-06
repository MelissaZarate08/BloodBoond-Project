package com.example.bloodboond.features.request.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bloodboond.features.request.presentation.viewmodels.RequestsViewModel
import com.example.bloodboond.features.request.presentation.viewmodels.RequestsViewModelFactory


@Composable
fun RequestsScreen(
    factory: RequestsViewModelFactory
) {
    val viewModel: RequestsViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.loadAllRequests() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        if (uiState.isLoading) CircularProgressIndicator()
        uiState.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        LazyColumn {
            items(uiState.requests) { request ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { viewModel.loadRequestById(request.id) }) {

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Paciente: ${request.pacienteNombre}")
                        Text("Tipo Sangre: ${request.tipoSangre}")
                        Text("Estado: ${request.estado}")
                    }
                }
            }
        }
    }
}