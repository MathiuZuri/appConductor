package com.example.appconductor.core.tracking

data class GpsSample(
    val tsMillis: Long,
    val lat: Double,
    val lon: Double,
    val speedMS: Double? = null,
    val accuracyM: Float? = null
)

/** Configuración de filtro/muestreo. */
data class GpsSamplerConfig(
    val minAccuracyM: Float = 50f,          // descartar si accuracy > 50m
    val minDistanceM: Float = 10f,          // exigir al menos 10m desde el último aceptado
    val minIntervalMillis: Long = 5_000L,   // o 5s desde el último aceptado
    val maxIntervalMillis: Long = 30_000L   // si pasa esto, forzar aceptar el siguiente
)

class GpsSampler(
    private val config: GpsSamplerConfig = GpsSamplerConfig()
) {
    private var lastAccepted: GpsSample? = null

    /** Devuelve sample aceptado o null si lo filtra. */
    fun evaluate(candidate: GpsSample): GpsSample? {
        val acc = candidate.accuracyM
        if (acc != null && acc > config.minAccuracyM) return null

        val last = lastAccepted ?: run {
            lastAccepted = candidate
            return candidate
        }

        val dt = candidate.tsMillis - last.tsMillis
        if (dt >= config.maxIntervalMillis) {
            lastAccepted = candidate
            return candidate
        }

        val d = haversine(last.lat, last.lon, candidate.lat, candidate.lon)
        if (d >= config.minDistanceM || dt >= config.minIntervalMillis) {
            lastAccepted = candidate
            return candidate
        }
        return null
    }

    fun reset() { lastAccepted = null }

    private fun haversine(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Float {
        val R = 6371000.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = kotlin.math.sin(dLat/2) * kotlin.math.sin(dLat/2) +
                kotlin.math.cos(Math.toRadians(lat1)) *
                kotlin.math.cos(Math.toRadians(lat2)) *
                kotlin.math.sin(dLon/2) * kotlin.math.sin(dLon/2)
        val c = 2 * kotlin.math.atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1-a))
        return (R * c).toFloat()
    }
}