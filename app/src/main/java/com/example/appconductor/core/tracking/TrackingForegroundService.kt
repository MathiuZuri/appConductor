package com.example.appconductor.core.tracking

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.example.appconductor.notification.NotificationIds
import com.example.appconductor.service.NotificationFactory
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class TrackingForegroundService : LifecycleService() {

    @Inject lateinit var locationManager: LocationUpdatesManager
    @Inject lateinit var notificationFactory: NotificationFactory
    @Inject lateinit var trackerState: TrackerStateStore
    @Inject lateinit var sampler: GpsSampler

    interface GpsSampleHandler {
        suspend fun onSample(sample: GpsSample)
    }

    @Inject lateinit var gpsHandler: GpsSampleHandler

    private var job: Job? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Llama a super para registrar correctamente el lifecycle de la service
        val superRes = super.onStartCommand(intent, flags, startId)

        when (intent?.action) {
            ACTION_START -> startTracking()
            ACTION_STOP  -> stopTracking()
        }
        // Puedes devolver START_STICKY o superRes; aquí dejamos START_STICKY
        return Service.START_STICKY
    }

    private fun startTracking() {
        val noti = notificationFactory.createTrackingNotification(
            contentText = "Obteniendo ubicación…",
            subText = null,
            paused = false
        )
        startForeground(NotificationIds.FOREGROUND_TRACKING, noti)

        if (job?.isActive == true) return
        job = lifecycleScope.launch {
            locationManager.locationFlow().collectLatest { fix ->
                val accepted = sampler.evaluate(
                    GpsSample(
                        tsMillis = fix.tsMillis,
                        lat = fix.lat,
                        lon = fix.lon,
                        speedMS = fix.speedMS,
                        accuracyM = fix.accuracyM
                    )
                )
                if (accepted != null) {
                    gpsHandler.onSample(accepted)
                }
            }
        }
    }

    private fun stopTracking() {
        job?.cancel()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onBind(intent: Intent): IBinder? = super.onBind(intent)

    override fun onDestroy() {
        job?.cancel()
        super.onDestroy()
    }

    companion object {
        const val ACTION_START = "com.example.appconductor.core.tracking.START"
        const val ACTION_STOP  = "com.example.appconductor.core.tracking.STOP"
    }
}