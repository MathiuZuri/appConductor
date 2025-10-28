package com.example.appconductor.data.remote.dto

/**
 * Mapea a public."RegistroGps"
 * Lat/Lon/geom son TEXT en tu BD remota → aquí los mandamos como String.
 */
data class RegistroGpsDto(
    val microBusId: Int,
    val tsMillis: Long,
    val latitud: String,
    val longitud: String,
    val geom: String? = null,
    val velocidadMS: Double? = null
)

data class RegistroGpsBatchDto(
    val items: List<RegistroGpsDto>
)