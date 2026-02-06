package com.example.bloodboond.features.request.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bloodboond.features.request.domain.entities.Request

@Composable
fun RequestCard(
    request: Request,
    onDonateClick: (requestId: Int, amount: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // Nota: Ya no filtramos aquí con 'if return' para evitar huecos en la UI.
    // El filtrado se hace en HomeRequestScreen.

    var showDonateDialog by remember { mutableStateOf(false) }
    var donateAmount by remember { mutableStateOf("") }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // COLUMNA IZQUIERDA: TIPO DE SANGRE
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = request.tipoSangre ?: "S/D",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // COLUMNA CENTRAL: DATOS
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = request.pacienteNombre ?: "Paciente",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocalHospital, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = request.hospitalUbicacion ?: "Sin ubicación",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // BADGE DE UNIDADES (COLOR NARANJA)
                Surface(
                    color = Color(0xFFFFF3E0), // Fondo naranja muy pálido
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "Requiere ${request.unidadesRequeridas} unidades",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFEF6C00), // Texto Naranja Intenso
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // COLUMNA DERECHA: BOTÓN DONAR
            IconButton(
                onClick = { showDonateDialog = true },
                modifier = Modifier
                    .size(40.dp)
                    .border(1.dp, MaterialTheme.colorScheme.primary, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Donar",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }

    // DIÁLOGO DE DONACIÓN
    if (showDonateDialog) {
        val inputAmount = donateAmount.toIntOrNull() ?: 0
        val isExceeded = inputAmount > request.unidadesRequeridas
        val isValid = inputAmount > 0 && !isExceeded

        AlertDialog(
            containerColor = Color.White,
            titleContentColor = Color.Black,
            textContentColor = Color.Black,
            onDismissRequest = {
                showDonateDialog = false
                donateAmount = ""
            },
            icon = {
                Icon(Icons.Default.Bloodtype, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
            },
            title = { Text(text = "Donar a ${request.pacienteNombre}") },
            text = {
                Column {
                    Text(
                        text = "Unidades necesarias: ${request.unidadesRequeridas}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = donateAmount,
                        onValueChange = { if (it.all { c -> c.isDigit() }) donateAmount = it },
                        label = { Text("Cantidad a donar") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            cursorColor = MaterialTheme.colorScheme.primary,
                            focusedLabelColor = MaterialTheme.colorScheme.primary,
                            focusedTextColor = Color.Black,
                            unfocusedTextColor = Color.Black
                        ),
                        isError = isExceeded,
                        supportingText = {
                            if (isExceeded) {
                                Text("¡Solo faltan ${request.unidadesRequeridas}!", color = Color.Red)
                            }
                        }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (isValid) {
                            onDonateClick(request.id, inputAmount)
                            showDonateDialog = false
                            donateAmount = ""
                        }
                    },
                    enabled = isValid,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = Color.White
                    )
                ) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDonateDialog = false }) {
                    Text("Cancelar", color = Color.Gray)
                }
            }
        )
    }
}