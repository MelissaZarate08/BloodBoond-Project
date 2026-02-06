package com.example.bloodboond.features.donation.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bloodboond.features.donation.domain.entities.Donation
import com.example.bloodboond.features.donation.presentation.components.DonationCard
import com.example.bloodboond.features.donation.presentation.models.DonationUiModel
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModel
import com.example.bloodboond.features.donation.presentation.viewmodels.DonationsViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListDonationScreen(
    factory: DonationsViewModelFactory,
    onBack: () -> Unit
) {
    val viewModel: DonationsViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.loadAllDonations() }

    var showEditDialog by remember { mutableStateOf(false) }
    var donationToEdit by remember { mutableStateOf<Donation?>(null) }
    var unidadesRequeridasOriginal by remember { mutableStateOf(0) }

    // Lista combinada UI Model
    var donationsUiList by remember { mutableStateOf<List<DonationUiModel>>(emptyList()) }

    LaunchedEffect(uiState.donations) {
        if (uiState.donations.isNotEmpty()) {
            val requests = viewModel.loadAllRequestsForUi()
            donationsUiList = viewModel.mapDonationsWithRequests(uiState.donations, requests)
        } else {
            donationsUiList = emptyList()
        }
    }

    Scaffold(
        containerColor = Color(0xFFF9F9F9), // Fondo gris suave (Igual que HomeRequest)
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Mis Donaciones",
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar", tint = Color.Black)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {

            // DIALOGO DE EDICIÓN
            if (showEditDialog && donationToEdit != null) {
                EditDonationDialog(
                    donation = donationToEdit!!,
                    unidadesRequeridasOriginal = unidadesRequeridasOriginal,
                    onDismiss = {
                        showEditDialog = false
                        donationToEdit = null
                    },
                    onConfirm = { updatedDonation, nuevasUnidadesRequeridas ->
                        viewModel.updateDonation(updatedDonation)
                        // Actualizamos la lista localmente para reflejar el cambio inmediato
                        donationsUiList = donationsUiList.map {
                            if (it.donation.id == updatedDonation.id) {
                                it.copy(
                                    donation = updatedDonation,
                                    unidadesRequeridas = nuevasUnidadesRequeridas,
                                    cantidad = updatedDonation.cantidad
                                )
                            } else it
                        }
                        showEditDialog = false
                        donationToEdit = null
                    }
                )
            }

            // CONTENIDO PRINCIPAL
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                uiState.error != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Error: ${uiState.error}", color = Color.Red)
                        Button(onClick = { viewModel.loadAllDonations() }) { Text("Reintentar") }
                    }
                }

                donationsUiList.isEmpty() -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolunteerActivism,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(60.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("No tienes donaciones registradas.", color = Color.Gray)
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(top = 20.dp, bottom = 20.dp)
                    ) {
                        items(
                            items = donationsUiList,
                            key = { it.donation.id }
                        ) { donationUi ->
                            DonationCard(
                                donationUi = donationUi,
                                onDelete = { viewModel.deleteDonation(donationUi.donation.id) },
                                onEditClick = {
                                    if (donationUi.donation.id != 0) {
                                        donationToEdit = donationUi.donation
                                        unidadesRequeridasOriginal = donationUi.unidadesRequeridas
                                        showEditDialog = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

// COMPONENTE DIALOGO DE EDICIÓN (Mantenido aquí para facilitar la copia)
@Composable
fun EditDonationDialog(
    donation: Donation,
    unidadesRequeridasOriginal: Int,
    onDismiss: () -> Unit,
    onConfirm: (Donation, Int) -> Unit
) {
    var unidadesText by remember { mutableStateOf(donation.cantidad.toString()) }
    var unidadesCalculadas by remember { mutableStateOf(unidadesRequeridasOriginal) }
    var errorText by remember { mutableStateOf("") }

    LaunchedEffect(unidadesText) {
        val nuevasUnidades = unidadesText.toIntOrNull() ?: donation.cantidad
        val diferencia = nuevasUnidades - donation.cantidad
        // Calculamos cuántas faltarían si aplicamos este cambio
        unidadesCalculadas = unidadesRequeridasOriginal - diferencia

        errorText = when {
            nuevasUnidades <= 0 -> "La cantidad debe ser mayor que 0"
            unidadesCalculadas < 0 -> "¡Excede lo necesario! (Máx extra: $unidadesRequeridasOriginal)"
            else -> ""
        }
    }

    AlertDialog(
        containerColor = Color.White,
        titleContentColor = Color.Black,
        textContentColor = Color.Black,
        onDismissRequest = onDismiss,
        title = { Text("Editar Donación") },
        text = {
            Column {
                Text(
                    "Paciente: ${donation.pacienteNombre}",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = unidadesText,
                    onValueChange = { value ->
                        if (value.all { it.isDigit() }) unidadesText = value
                    },
                    label = { Text("Cantidad donada") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    isError = errorText.isNotEmpty(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        cursorColor = MaterialTheme.colorScheme.primary,
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                if (errorText.isNotEmpty()) {
                    Text(
                        text = errorText,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val nuevasUnidades = unidadesText.toIntOrNull() ?: donation.cantidad
                    if (errorText.isEmpty()) {
                        onConfirm(
                            donation.copy(cantidad = nuevasUnidades),
                            unidadesCalculadas.coerceAtLeast(0)
                        )
                    }
                },
                enabled = errorText.isEmpty(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Guardar", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = Color.Gray)
            }
        }
    )
}