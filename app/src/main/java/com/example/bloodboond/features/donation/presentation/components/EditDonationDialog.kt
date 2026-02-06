package com.example.bloodboond.features.donation.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bloodboond.features.donation.domain.entities.Donation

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