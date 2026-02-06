package com.example.bloodboond.features.donation.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bloodboond.features.donation.presentation.models.DonationUiModel

@Composable
fun DonationCard(
    donationUi: DonationUiModel,
    onDelete: () -> Unit,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val donation = donationUi.donation

    // Configuración de colores según estado
    val (statusBgColor, statusTextColor) = when (donation.estado) {
        "Completada" -> Color(0xFFE8F5E9) to Color(0xFF2E7D32) // Verde suave / Verde fuerte
        else -> Color(0xFFFFF3E0) to Color(0xFFEF6C00) // Naranja suave / Naranja fuerte
    }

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
            // COLUMNA IZQUIERDA: TIPO DE SANGRE (Círculo Rojo)
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = donation.tipoSangre ?: "?",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // COLUMNA CENTRAL: DATOS
            Column(modifier = Modifier.weight(1f)) {
                // Nombre del Paciente
                Text(
                    text = donation.pacienteNombre ?: "Paciente",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Icono y etiqueta pequeña
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Donante: Tú",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Badge de Cantidad Donada (Resaltado)
                Surface(
                    color = statusBgColor,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = "Donaste: ${donationUi.cantidad} u. (${donation.estado})",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = statusTextColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // COLUMNA DERECHA: ACCIONES
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center
            ) {
                // Botón Editar
                IconButton(
                    onClick = onEditClick,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Botón Eliminar
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar",
                        tint = Color(0xFFE53935), // Rojo error suave
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}