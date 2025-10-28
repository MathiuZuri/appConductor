package com.example.appconductor.data.remote.dto

/**
 * Mapea a public."RutaEjecucion"
 * Campos de tiempo en millis para evitar java.time.Instant.
 */
data class RutaEjecucionDto(
    val idRutaEjecucion: Int? = null,
    val rutasIdRutas: Int,
    val microBusIdMicroBus: Int,
    val fechaHoraInicioMillis: Long,
    val fechaHoraFinMillis: Long? = null,
    val estado: Boolean? = null,
    val proximoPunto: String? = null,
    val tiempoAproximadoProximoPunto: Int? = null,
    val puntoAnterior: String? = null
)