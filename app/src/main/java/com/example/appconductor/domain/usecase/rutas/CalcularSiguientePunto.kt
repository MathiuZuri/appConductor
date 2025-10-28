package com.example.appconductor.domain.usecase.rutas

import com.example.appconductor.core.common.DistanceCalculator
import com.example.appconductor.core.common.TimeProvider
import com.example.appconductor.domain.model.NextPointInfo
import com.example.appconductor.domain.model.RutaPlantilla
import javax.inject.Inject
import kotlin.math.roundToLong

class CalcularSiguientePunto @Inject constructor(
    private val time: TimeProvider
) {
    /**
     * Calcula el punto siguiente a partir de posición actual y la plantilla de ruta.
     * Heurística: el primer punto a menos de 200m por delante, o el más cercano.
     */
    operator fun invoke(
        ruta: RutaPlantilla,
        latActual: Double,
        lonActual: Double,
        velocidadMS: Double? // puede ser null si no hay
    ): NextPointInfo {
        if (ruta.puntos.isEmpty()) {
            return NextPointInfo(null, null, null, null, velocidadMS, null)
        }

        // Busca el punto más cercano
        var bestIdx = 0
        var bestDist = Double.MAX_VALUE
        ruta.puntos.forEachIndexed { i, p ->
            val plat = p.latAsDouble() ?: return@forEachIndexed
            val plon = p.lonAsDouble() ?: return@forEachIndexed
            val d = DistanceCalculator.distanceMeters(latActual, lonActual, plat, plon)
            if (d < bestDist) {
                bestDist = d
                bestIdx = i
            }
        }

        // Intenta "mirar hacia delante" un punto si existe
        val idxSiguiente = (bestIdx + 1).coerceAtMost(ruta.puntos.lastIndex)
        val next = ruta.puntos[idxSiguiente]
        val nombre = next.nombre
        val nextId = next.idPuntoRutaRemoteId

        // Estima ETA simple: si hay velocidad, distancia / vel. Si no, usa tiempoEstimado del punto si existe
        val now = time.nowMillis()
        val etaMillis = when {
            velocidadMS != null && velocidadMS > 0.5 -> (now + (bestDist / velocidadMS * 1000.0)).roundToLong()
            next.tiempoEstimadoMinDesdePrev != null  -> now + (next.tiempoEstimadoMinDesdePrev.toLong() * 60_000L)
            else -> null
        }

        return NextPointInfo(
            nextPuntoId = nextId,
            nextPuntoNombre = nombre,
            indiceSiguiente = idxSiguiente,
            distanciaM = bestDist,
            velocidadMS = velocidadMS,
            etaMillis = etaMillis
        )
    }
}