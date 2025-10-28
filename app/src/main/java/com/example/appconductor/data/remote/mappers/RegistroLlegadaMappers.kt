package com.example.appconductor.data.remote.mappers

import com.example.appconductor.data.registroLlegada.RegistroLlegadaEntity
import com.example.appconductor.data.remote.dto.RegistroLlegadaDto

/**
 * Local -> remoto ("HistorialNavegacion").
 * Necesitamos el id remoto del RegistroGps para enviar el vínculo.
 */
fun RegistroLlegadaEntity.toDto(registroGpsIdRemoto: Int): RegistroLlegadaDto =
    RegistroLlegadaDto(
        idHistorialNavegacion = remoteId,
        puntoRutaId = puntoRutaRemoteId,
        registroGpsId = registroGpsIdRemoto,
        estado = estado ?: true
    )

/**
 * Alternativa si ya tienes registroGpsRemoteId en el entity.
 * Devuelve null si falta.
 */
fun RegistroLlegadaEntity.toDtoOrNull(): RegistroLlegadaDto? {
    val gpsId = registroGpsRemoteId ?: return null
    return RegistroLlegadaDto(
        idHistorialNavegacion = remoteId,
        puntoRutaId = puntoRutaRemoteId,
        registroGpsId = gpsId,
        estado = estado ?: true
    )
}

/**
 * Remoto -> local (fallback). Útil si haces pull parcial y quieres
 * crear una fila local mínima para UI/consistencia.
 */
fun RegistroLlegadaDto.toEntityFallback(
    ejecucionLocalId: Long? = null,
    microBusRemoteId: Int? = null,
    horaLlegadaMillis: Long? = null
): RegistroLlegadaEntity =
    RegistroLlegadaEntity(
        localId = 0L,
        remoteId = idHistorialNavegacion,
        puntoRutaRemoteId = puntoRutaId,
        registroGpsRemoteId = registroGpsId,
        registroGpsLocalId = null,
        estado = estado,
        horaLlegadaMillis = horaLlegadaMillis,
        latitudText = null,
        longitudText = null,
        ejecucionLocalId = ejecucionLocalId,
        microBusRemoteId = microBusRemoteId,
        synced = false
    )