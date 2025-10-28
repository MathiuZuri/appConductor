package com.example.appconductor.data.remote.mappers

import com.example.appconductor.data.remote.dto.PuntoRutaDto
import com.example.appconductor.data.remote.dto.RutaDto
import com.example.appconductor.data.remote.dto.RutaPlantillaDto
import com.example.appconductor.data.routecache.PuntoRutaCache
import com.example.appconductor.data.routecache.RutaPlantillaEntity

fun RutaPlantillaDto.toCacheEntity(): RutaPlantillaEntity =
    RutaPlantillaEntity(
        rutaRemoteId = ruta.idRutas,
        nombreRuta = ruta.nombreRuta,
        geom = ruta.geom,
        geomIda = ruta.geomIda,
        geomVuelta = ruta.geomVuelta,
        tiempoEstimadoTotalMin = ruta.tiempoEstimadoTotalMin,
        puntos = puntos.map { it.toCache() },
        updatedAtMillis = System.currentTimeMillis()
    )

fun RutaPlantillaEntity.toDto(): RutaPlantillaDto =
    RutaPlantillaDto(
        ruta = RutaDto(
            idRutas = rutaRemoteId,
            nombreRuta = nombreRuta,
            geom = geom,
            geomIda = geomIda,
            geomVuelta = geomVuelta,
            tiempoEstimadoTotalMin = tiempoEstimadoTotalMin
        ),
        puntos = puntos.map { it.toDto(rutaRemoteId) }
    )

private fun PuntoRutaDto.toCache(): PuntoRutaCache =
    PuntoRutaCache(
        idPuntoRutaRemoteId = idPuntoRuta,
        nombre = nombrePuntoRuta,
        orden = orden,
        latitudText = latitud,
        longitudText = longitud,
        geomText = geom,
        tiempoEstimadoMinDesdePrev = tiempoEstimadoMinutoDesdePrev,
        tipoSentidoRemoteId = tipoSentidoId,
        radioDeteccionM = radioDeteccionM
    )

private fun PuntoRutaCache.toDto(rutaId: Int): PuntoRutaDto =
    PuntoRutaDto(
        idPuntoRuta = idPuntoRutaRemoteId,
        rutasIdRutas = rutaId,
        orden = orden,
        nombrePuntoRuta = nombre,
        latitud = latitudText,
        longitud = longitudText,
        geom = geomText,
        tiempoEstimadoMinutoDesdePrev = tiempoEstimadoMinDesdePrev,
        tipoSentidoId = tipoSentidoRemoteId,
        radioDeteccionM = radioDeteccionM
    )