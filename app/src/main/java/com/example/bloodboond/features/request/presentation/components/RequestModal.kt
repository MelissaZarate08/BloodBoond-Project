package com.example.bloodboond.features.request.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bloodboond.features.request.domain.entities.Request

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRequestModal(
    onDismiss: () -> Unit,
    onConfirm: (Request) -> Unit
) {
    val sheetState = rememberModalBottomSheetState()

    var nombrePaciente by remember { mutableStateOf("") }
    var tipoSangre by remember { mutableStateOf("O+") }
    var hospital by remember { mutableStateOf("") }
    var unidades by remember { mutableStateOf("1") }
    var expanded by remember { mutableStateOf(false) }

    val opcionesSangre = listOf("O+", "O-", "A+", "A-", "B+", "B-", "AB+", "AB-")

    // Colores personalizados (Estilo Login)
    val customInputColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = MaterialTheme.colorScheme.primary,
        cursorColor = MaterialTheme.colorScheme.primary,
        focusedLabelColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = Color.LightGray,
        focusedTextColor = Color.Black,
        unfocusedTextColor = Color.Black
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color.White // Fondo blanco limpio
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 50.dp), // Espacio abajo
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Nueva Solicitud",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )

            Text("Ingresa los datos del paciente que necesita ayuda.", color = Color.Gray)

            OutlinedTextField(
                value = nombrePaciente,
                onValueChange = { nombrePaciente = it },
                label = { Text("Nombre del Paciente") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = customInputColors
            )

            // Selector de Sangre con estilo
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = tipoSangre,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de Sangre") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = customInputColors
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    opcionesSangre.forEach { opcion ->
                        DropdownMenuItem(
                            text = { Text(opcion, color = Color.Black) },
                            onClick = {
                                tipoSangre = opcion
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = hospital,
                onValueChange = { hospital = it },
                label = { Text("Hospital / Clínica") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = customInputColors
            )

            OutlinedTextField(
                value = unidades,
                onValueChange = { if (it.all { c -> c.isDigit() }) unidades = it },
                label = { Text("Unidades requeridas") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = customInputColors
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    onConfirm(
                        Request(
                            id = 0,
                            pacienteNombre = nombrePaciente,
                            tipoSangre = tipoSangre,
                            hospitalUbicacion = hospital,
                            unidadesRequeridas = unidades.toIntOrNull() ?: 1,
                            estado = "Abierta",
                            creadoPor = 0
                        )
                    )
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(25.dp),
                enabled = nombrePaciente.isNotBlank() && hospital.isNotBlank() && unidades.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.White,
                    disabledContainerColor = Color.LightGray
                )
            ) {
                Text("Publicar Solicitud", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}