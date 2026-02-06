package com.example.bloodboond.features.request.data.datasources.remote.mapper

import com.example.bloodboond.features.request.data.datasources.remote.model.RequestResponse
import com.example.bloodboond.features.request.domain.entities.Request

fun RequestResponse.toDomain(): Request {
    return Request(
        id = id,
        pacienteNombre = pacienteNombre,
        tipoSangre = tipoSangre,
        hospitalUbicacion = hospitalUbicacion,
        unidadesRequeridas = unidadesRequeridas,
        estado = estado,
        creadoPor = creadoPor
    )
}