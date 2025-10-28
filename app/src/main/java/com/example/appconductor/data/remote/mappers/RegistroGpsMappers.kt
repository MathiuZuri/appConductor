package com.example.appconductor.data.remote.mappers

import com.example.appconductor.data.registroGps.RegistroGpsEntity
import com.example.appconductor.data.remote.dto.RegistroGpsBatchDto
import com.example.appconductor.data.remote.dto.RegistroGpsDto

/**
 * Entity local -> DTO remoto (estricto).
 * Requiere latitudText/longitudText no nulos.
 */
fun RegistroGpsEntity.toRemoteItem(): RegistroGpsDto =
    RegistroGpsDto(
        microBusId = microBusRemoteId,
        tsMillis = timestampMillis,
        latitud = requireNotNull(latitudText) { "latitudText requerido para sync" },
        longitud = requireNotNull(longitudText) { "longitudText requerido para sync" },
        geom = geomText,
        velocidadMS = velocidadMS
    )

/**
 * Versión segura: devuelve null si faltan lat/lon.
 */
fun RegistroGpsEntity.toRemoteItemOrNull(): RegistroGpsDto? {
    val lat = latitudText ?: return null
    val lon = longitudText ?: return null
    return RegistroGpsDto(
        microBusId = microBusRemoteId,
        tsMillis = timestampMillis,
        latitud = lat,
        longitud = lon,
        geom = geomText,
        velocidadMS = velocidadMS
    )
}

fun List<RegistroGpsEntity>.toRemoteBatch(): RegistroGpsBatchDto =
    RegistroGpsBatchDto(items = this.mapNotNull { it.toRemoteItemOrNull() })

/**
 * Si necesitas hidratar localmente desde un DTO remoto (por ejemplo, pull),
 * puedes usar este helper. remoteId queda null salvo que lo definas aparte.
 */
fun RegistroGpsDto.toEntity(ejecucionLocalId: Long? = null): RegistroGpsEntity =
    RegistroGpsEntity(
        localId = 0L,
        remoteId = null,
        microBusRemoteId = microBusId,
        ejecucionLocalId = ejecucionLocalId,
        timestampMillis = tsMillis,
        latitudText = latitud,
        longitudText = longitud,
        geomText = geom,
        velocidadMS = velocidadMS,
        synced = false
    )