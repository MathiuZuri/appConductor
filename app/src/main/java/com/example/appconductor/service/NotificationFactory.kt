package com.example.appconductor.service

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.appconductor.MainActivity
import com.example.appconductor.notification.NotificationChannels
import com.example.appconductor.notification.NotificationIds
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationFactory @Inject constructor(
    @ApplicationContext private val context: Context
) {

    init {
        // Crear canales una única vez (idempotente)
        NotificationChannels.createAll(context)
    }

    private fun mainPendingIntent(): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        return PendingIntent.getActivity(context, 0, intent, flags)
    }

    fun createTrackingNotification(
        contentText: String,
        subText: String? = null,
        paused: Boolean = false
    ) = NotificationCompat.Builder(context, NotificationChannels.TRACKING)
        .setSmallIcon(android.R.drawable.ic_menu_mylocation)
        .setContentTitle(if (paused) "Tracking pausado" else "Tracking en ruta")
        .setContentText(contentText)
        .setSubText(subText)
        .setContentIntent(mainPendingIntent())
        .setOngoing(true)
        .setOnlyAlertOnce(true)
        .setCategory(NotificationCompat.CATEGORY_SERVICE)
        .setPriority(NotificationCompat.PRIORITY_LOW)
        .apply {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            }
        }
        .build()

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showSyncNotification(text: String) {
        val noti = NotificationCompat.Builder(context, NotificationChannels.SYNC)
            .setSmallIcon(android.R.drawable.stat_notify_sync)
            .setContentTitle("Sincronizando")
            .setContentText(text)
            .setPriority(NotificationCompat.PRIORITY_MIN)
            .setOnlyAlertOnce(true)
            .build()

        NotificationManagerCompat.from(context)
            .notify(NotificationIds.SYNC_STATUS, noti)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun showPaymentNotification(title: String, text: String) {
        val noti = NotificationCompat.Builder(context, NotificationChannels.PAYMENTS)
            .setSmallIcon(android.R.drawable.ic_dialog_info) // icono seguro
            .setContentTitle(title)
            .setContentText(text)
            .setAutoCancel(true)
            .setContentIntent(mainPendingIntent())
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        NotificationManagerCompat.from(context)
            .notify(NotificationIds.PAYMENT_EVENT, noti)
    }
}