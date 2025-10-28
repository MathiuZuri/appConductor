package com.example.appconductor.domain.model

data class RegistroGps(
    val localId: Long,
    val remoteId: Int? = null,
    val ejecucionLocalId: Long? = null,
    val microBusRemoteId: Int,
    val tsMillis: Long,
    val lat: Double? = null,
    val lon: Double? = null,
    val speedMS: Double? = null
)