package com.example.appconductor.data.remote.mappers

import com.example.appconductor.data.ejecucionRuta.RutaEjecucionEntity
import com.example.appconductor.data.remote.dto.RutaEjecucionDto

// Opcional: versión segura que devuelve null si faltan datos obligatorios
fun RutaEjecucionEntity.toDtoOrNull(): RutaEjecucionDto? {
    val rutaId = rutasRemoteId ?: return null
    val microId = microBusRemoteId ?: return null
    val inicio = fechaHoraInicioMillis ?: return null

    return RutaEjecucionDto(
        idRutaEjecucion = remoteId,
        rutasIdRutas = rutaId,
        microBusIdMicroBus = microId,
        fechaHoraInicioMillis = inicio,
        fechaHoraFinMillis = fechaHoraFinMillis,
        estado = estadoEnCurso,
        proximoPunto = proximoPunto,
        tiempoAproximadoProximoPunto = tiempoAproxProximoPuntoMin,
        puntoAnterior = puntoAnterior
    )
}

// Versión estricta: falla si faltan campos clave
fun RutaEjecucionEntity.toDto(): RutaEjecucionDto =
    RutaEjecucionDto(
        idRutaEjecucion = remoteId,
        rutasIdRutas = requireNotNull(rutasRemoteId) { "rutasRemoteId requerido para sync" },
        microBusIdMicroBus = requireNotNull(microBusRemoteId) { "microBusRemoteId requerido para sync" },
        fechaHoraInicioMillis = requireNotNull(fechaHoraInicioMillis) { "fechaHoraInicioMillis requerido para sync" },
        fechaHoraFinMillis = fechaHoraFinMillis,
        estado = estadoEnCurso,
        proximoPunto = proximoPunto,
        tiempoAproximadoProximoPunto = tiempoAproxProximoPuntoMin,
        puntoAnterior = puntoAnterior
    )

fun RutaEjecucionDto.toEntity(): RutaEjecucionEntity =
    RutaEjecucionEntity(
        localId = 0L,
        remoteId = idRutaEjecucion,
        rutasRemoteId = rutasIdRutas,
        microBusRemoteId = microBusIdMicroBus,
        fechaHoraInicioMillis = fechaHoraInicioMillis,
        fechaHoraFinMillis = fechaHoraFinMillis,
        estadoEnCurso = estado,
        proximoPunto = proximoPunto,
        tiempoAproxProximoPuntoMin = tiempoAproximadoProximoPunto,
        puntoAnterior = puntoAnterior,
        // flags/fechas locales
        synced = false,
        softDeleted = false,
        createdAtMillis = System.currentTimeMillis(),
        updatedAtMillis = System.currentTimeMillis()
    )

// Útil cuando quieres actualizar una fila local existente con datos remotos
fun RutaEjecucionDto.mergeInto(current: RutaEjecucionEntity): RutaEjecucionEntity =
    current.copy(
        remoteId = idRutaEjecucion,
        rutasRemoteId = rutasIdRutas,
        microBusRemoteId = microBusIdMicroBus,
        fechaHoraInicioMillis = fechaHoraInicioMillis,
        fechaHoraFinMillis = fechaHoraFinMillis,
        estadoEnCurso = estado,
        proximoPunto = proximoPunto,
        tiempoAproxProximoPuntoMin = tiempoAproximadoProximoPunto,
        puntoAnterior = puntoAnterior,
        updatedAtMillis = System.currentTimeMillis()
    )