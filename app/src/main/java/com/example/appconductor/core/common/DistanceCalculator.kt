package com.example.appconductor.core.common

import kotlin.math.*

object DistanceCalculator {
    private const val R = 6371000.0 // Radio tierra (m)
    /** Haversine entre dos puntos (grados) → metros */
    fun distanceMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat/2).pow(2.0) + cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLon/2).pow(2.0)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return R * c
    }
    /** Velocidad media m/s entre dos puntos y tiempos en millis. */
    fun speedMS(distMeters: Double, t1Millis: Long, t2Millis: Long): Double? {
        val dt = (t2Millis - t1Millis) / 1000.0
        if (dt <= 0.0) return null
        return distMeters / dt
    }
}