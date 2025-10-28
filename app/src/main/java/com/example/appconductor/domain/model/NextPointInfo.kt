package com.example.appconductor.domain.model

data class NextPointInfo(
    val nextPuntoId: Int?,
    val nextPuntoNombre: String?,
    val indiceSiguiente: Int?,
    val distanciaM: Double?,
    val velocidadMS: Double?,
    val etaMillis: Long?
)