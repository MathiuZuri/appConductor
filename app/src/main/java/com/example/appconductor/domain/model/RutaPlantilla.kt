package com.example.appconductor.domain.model

data class RutaPlantilla(
    val rutaRemoteId: Int,
    val nombreRuta: String? = null,
    val geom: String? = null,
    val geomIda: String? = null,
    val geomVuelta: String? = null,
    val tiempoEstimadoTotalMin: Int? = null,
    val puntos: List<PuntoRuta> = emptyList()
)

data class PuntoRuta(
    val idPuntoRutaRemoteId: Int,
    val nombre: String? = null,
    val orden: Int? = null,
    val latitudText: String? = null,
    val longitudText: String? = null,
    val geomText: String? = null,
    val tiempoEstimadoMinDesdePrev: Int? = null,
    val tipoSentidoRemoteId: Int? = null,
    val radioDeteccionM: Int? = null
) {
    fun latAsDouble(): Double? = latitudText?.toDoubleOrNull()
    fun lonAsDouble(): Double? = longitudText?.toDoubleOrNull()
}