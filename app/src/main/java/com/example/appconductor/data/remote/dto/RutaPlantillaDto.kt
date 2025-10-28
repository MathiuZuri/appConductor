package com.example.appconductor.data.remote.dto

/**
 * Ruta + lista de puntos para cache y dibujo de mapa (osmdroid).
 * Se nutre de public."Rutas" y public."PuntoRuta".
 */
data class RutaDto(
    val idRutas: Int,
    val nombreRuta: String?,
    val geom: String?,
    val geomIda: String?,
    val geomVuelta: String?,
    val tiempoEstimadoTotalMin: Int?
)

data class PuntoRutaDto(
    val idPuntoRuta: Int,
    val rutasIdRutas: Int,
    val orden: Int?,
    val nombrePuntoRuta: String?,
    val latitud: String?,
    val longitud: String?,
    val geom: String?,
    val tiempoEstimadoMinutoDesdePrev: Int?,
    val tipoSentidoId: Int?,
    val radioDeteccionM: Int?
)

data class RutaPlantillaDto(
    val ruta: RutaDto,
    val puntos: List<PuntoRutaDto>
)