package com.example.appconductor.domain.model

data class RutaEjecucion(
    val localId: Long,
    val remoteId: Int? = null,
    val rutaRemoteId: Int? = null,
    val microBusRemoteId: Int? = null,
    val fechaHoraInicioMillis: Long? = null,
    val fechaHoraFinMillis: Long? = null,
    val enCurso: Boolean? = null,
    val proximoPunto: String? = null,
    val tiempoAproxProxPuntoMin: Int? = null,
    val puntoAnterior: String? = null
)