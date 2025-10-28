package com.example.appconductor.core.tracking

import android.annotation.SuppressLint
import android.content.Context
import android.os.Looper
import com.google.android.gms.location.*
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

data class LocationRequestConfig(
    val intervalMs: Long = 5_000L,
    val fastestIntervalMs: Long = 2_000L,
    val minDistanceM: Float = 5f,
    val priority: Int = Priority.PRIORITY_HIGH_ACCURACY
)

data class GpsFix(
    val tsMillis: Long,
    val lat: Double,
    val lon: Double,
    val speedMS: Double?,
    val accuracyM: Float?
)

@Singleton
class LocationUpdatesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val client by lazy { LocationServices.getFusedLocationProviderClient(context) }

    @SuppressLint("MissingPermission")
    fun locationFlow(cfg: LocationRequestConfig = LocationRequestConfig()): Flow<GpsFix> = callbackFlow {
        val request = LocationRequest.Builder(cfg.intervalMs)
            .setMinUpdateIntervalMillis(cfg.fastestIntervalMs)
            .setMinUpdateDistanceMeters(cfg.minDistanceM)
            .setPriority(cfg.priority)
            .build()

        val cb = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.locations.forEach { loc ->
                    trySend(
                        GpsFix(
                            tsMillis = loc.time,
                            lat = loc.latitude,
                            lon = loc.longitude,
                            speedMS = if (loc.hasSpeed()) loc.speed.toDouble() else null,
                            accuracyM = if (loc.hasAccuracy()) loc.accuracy else null
                        )
                    )
                }
            }
        }
        client.requestLocationUpdates(request, cb, Looper.getMainLooper())
        awaitClose { client.removeLocationUpdates(cb) }
    }
}