package com.example.appconductor.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationChannels {
    const val TRACKING = "tracking_channel"
    const val SYNC = "sync_channel"
    const val PAYMENTS = "payments_channel"

    fun createAll(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService(NotificationManager::class.java)

        val tracking = NotificationChannel(
            TRACKING,
            "Tracking en ruta",
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = "Ubicación en segundo plano y estado de la ruta."
            setShowBadge(false)
            enableVibration(false)
            enableLights(false)
        }

        val sync = NotificationChannel(
            SYNC,
            "Sincronización",
            NotificationManager.IMPORTANCE_MIN
        ).apply {
            description = "Subida de registros y sincronización de datos."
            setShowBadge(false)
            enableVibration(false)
            enableLights(false)
        }

        val payments = NotificationChannel(
            PAYMENTS,
            "Pagos / Wallet",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Alertas de pagos y movimientos de billetera."
            setShowBadge(true)
            enableVibration(true)
        }

        nm.createNotificationChannels(listOf(tracking, sync, payments))
    }
}