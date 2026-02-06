package com.example.bloodboond.features.request.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bloodboond.features.request.presentation.components.AddRequestModal
import com.example.bloodboond.features.request.presentation.components.RequestCard
import com.example.bloodboond.features.request.presentation.viewmodels.RequestsViewModel
import com.example.bloodboond.features.request.presentation.viewmodels.RequestsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRequestScreen(
    userName: String?,
    factory: RequestsViewModelFactory,
    onNavigateToDonate: () -> Unit
) {
    val viewModel: RequestsViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showAddModal by remember { mutableStateOf(false) }

    // CORRECCIÓN CLAVE: Filtramos la lista aquí.
    // Solo pasamos a la vista las que tienen unidades pendientes.
    // Al usar 'remember', evitamos recálculos innecesarios.
    val solicitudesActivas = remember(uiState.requests) {
        uiState.requests.filter { it.unidadesRequeridas > 0 }
    }

    LaunchedEffect(Unit) {
        viewModel.loadAllRequests()
    }

    Scaffold(
        containerColor = Color(0xFFF9F9F9), // Fondo gris muy suave
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "BloodBoond",
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 24.sp
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                ),
                actions = {
                    IconButton(onClick = onNavigateToDonate) {
                        Icon(
                            imageVector = Icons.Default.VolunteerActivism,
                            contentDescription = "Mis Donaciones",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddModal = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.size(65.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Solicitar", modifier = Modifier.size(30.dp))
            }
        }
    ) { innerPadding ->

        if (showAddModal) {
            AddRequestModal(
                onDismiss = { showAddModal = false },
                onConfirm = { newRequest ->
                    viewModel.createRequest(newRequest)
                    showAddModal = false
                }
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // CABECERA DE BIENVENIDA
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Hola, ${userName ?: "Usuario"}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "¿A quién podemos ayudar hoy?",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Solicitudes Urgentes",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // LÓGICA DE ESTADOS Y LISTA
            when {
                uiState.isLoading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                    }
                }
                uiState.error != null -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Error: ${uiState.error}", color = Color.Red)
                    }
                }
                // Usamos la lista filtrada 'solicitudesActivas' para verificar si está vacía
                solicitudesActivas.isEmpty() -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.VolunteerActivism, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(60.dp))
                            Text("No hay solicitudes urgentes", color = Color.Gray)
                        }
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(bottom = 100.dp)
                    ) {
                        // IMPORTANTE: Usamos 'items' con 'key'.
                        // La 'key' ayuda a Compose a entender qué item se borró para reacomodar la lista correctamente.
                        items(
                            items = solicitudesActivas,
                            key = { it.id } // Asegúrate que tu entidad Request tenga un 'val id: Int'
                        ) { request ->
                            RequestCard(
                                request = request,
                                onDonateClick = { _, cantidad ->
                                    viewModel.donateToRequest(request, cantidad)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}