package com.example.bloodboond.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Esquema Oscuro (Opcional, por ahora usa los morados por defecto o cámbialos si gustas)
private val DarkColorScheme = darkColorScheme(
    primary = BloodRed,
    secondary = BloodRed,
    tertiary = BloodRedLight
)

// Esquema Claro (AQUÍ PONEMOS TUS ROJOS)
private val LightColorScheme = lightColorScheme(
    primary = BloodRed,             // Todos los botones y bordes activos serán rojos
    secondary = BloodRed,           // Color secundario
    primaryContainer = BloodRedLight, // Fondo para tarjetas suaves o alertas
    onPrimary = androidx.compose.ui.graphics.Color.White // Texto sobre botones rojos

    /* Puedes sobrescribir otros si quieres
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    */
)

@Composable
fun BloodboondTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // IMPORTANTE: Ponemos dynamicColor en FALSE para forzar tus colores rojos
    // Si lo dejas en true, Android 12+ usará los colores del fondo de pantalla del usuario
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}