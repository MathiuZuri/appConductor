package com.example.appconductor.domain.model

data class RegistroLlegada(
    val localId: Long,
    val remoteId: Int? = null,
    val puntoRutaRemoteId: Int,
    val registroGpsRemoteId: Int? = null,
    val registroGpsLocalId: Long? = null,
    val estado: Boolean? = true,
    val horaLlegadaMillis: Long? = null,
    val latitudText: String? = null,
    val longitudText: String? = null,
    val ejecucionLocalId: Long? = null,
    val microBusRemoteId: Int? = null
)