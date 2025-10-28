package com.example.appconductor.data.remote.dto

/**
 * Mapea a public."HistorialNavegacion"
 * (Llegada = asociación entre un punto de ruta y un registro GPS)
 */
data class RegistroLlegadaDto(
    val idHistorialNavegacion: Int? = null,
    val puntoRutaId: Int,        // "puntoRuta_idPuntoRuta"
    val registroGpsId: Int,      // "registroGps_idRegistroGps"
    val estado: Boolean          // true = detectado/confirmado
)