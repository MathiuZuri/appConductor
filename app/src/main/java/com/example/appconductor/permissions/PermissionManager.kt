package com.example.appconductor.permissions

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Orquesta los permisos necesarios:
 * - Ubicación foreground: FINE (y COARSE implícito).
 * - Ubicación background (Android 10+): ACCESS_BACKGROUND_LOCATION.
 * - Notificaciones (Android 13+): POST_NOTIFICATIONS.
 * - BLE (Android 12L/13/14: BLUETOOTH_SCAN/CONNECT; <31 se usa ubicación para escaneo).
 *
 * No lanza diálogos directamente; prepara listas para usar con Activity Result APIs.
 */
@Singleton
class PermissionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {

    // ---------- Ubicación ----------
    fun requiredForegroundLocationPermissions(): Array<String> {
        // Con solicitar FINE basta; el sistema puede degradar a COARSE si el usuario elige “aproximada”.
        return arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION)
    }

    fun requiredBackgroundLocationPermissions(): Array<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            arrayOf(android.Manifest.permission.ACCESS_BACKGROUND_LOCATION)
        } else emptyArray()
    }

    fun hasForegroundLocation(): Boolean =
        hasAll(requiredForegroundLocationPermissions())

    fun hasBackgroundLocation(): Boolean =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            isGranted(android.Manifest.permission.ACCESS_BACKGROUND_LOCATION)
        } else {
            // En <29 no existe permiso separado de background; basta con FINE/COARSE.
            hasForegroundLocation()
        }

    // ---------- Notificaciones (Android 13+) ----------
    fun requiredNotificationPermissions(): Array<String> =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(android.Manifest.permission.POST_NOTIFICATIONS)
        } else emptyArray()

    fun hasPostNotifications(): Boolean =
        requiredNotificationPermissions().all { isGranted(it) }

    // ---------- Bluetooth LE ----------
    /**
     * Desde Android 12L/13 (SDK 31+), BLE requiere permisos runtime (SCAN/CONNECT/ADVERTISE).
     * Si solo escaneas y te conectas, no pidas ADVERTISE.
     */
    fun requiredBlePermissions(includeAdvertise: Boolean = false): Array<String> {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            buildList {
                add(android.Manifest.permission.BLUETOOTH_SCAN)
                add(android.Manifest.permission.BLUETOOTH_CONNECT)
                if (includeAdvertise) add(android.Manifest.permission.BLUETOOTH_ADVERTISE)
            }.toTypedArray()
        } else {
            // En <31 no hay permisos BLE runtime (BLUETOOTH/ADMIN son "normal").
            // Ojo: para escanear en <31 necesitas permiso de ubicación (already handled).
            emptyArray()
        }
    }

    fun hasBle(includeAdvertise: Boolean = false): Boolean =
        hasAll(requiredBlePermissions(includeAdvertise))

    // ---------- Combinadores ----------
    /**
     * Devuelve la lista de permisos que faltan para iniciar tracking:
     * - Ubicación fg obligatoria
     * - Opcional: bg location (para tracking en background real)
     * - Opcional: BLE (si usarás Arduino BLE)
     * - Opcional: notificaciones (recomendado en Android 13+)
     */
    fun missingTrackingPermissions(
        needBackgroundLocation: Boolean = true,
        needBle: Boolean = false,
        includeBleAdvertise: Boolean = false,
        needPostNotifications: Boolean = true
    ): Array<String> {
        val needed = mutableSetOf<String>()
        needed += requiredForegroundLocationPermissions()

        if (needBackgroundLocation) {
            needed += requiredBackgroundLocationPermissions()
        }
        if (needBle) {
            needed += requiredBlePermissions(includeBleAdvertise)
        }
        if (needPostNotifications) {
            needed += requiredNotificationPermissions()
        }
        return needed.filterNot { isGranted(it) }.toTypedArray()
    }

    fun shouldShowAnyRationale(activity: Activity, permissions: Array<String>): Boolean =
        permissions.any { activity.shouldShowRequestPermissionRationale(it) }

    // ---------- Utils ----------
    fun openAppSettings() {
        try {
            val intent = Intent(
                Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)
            ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            val intent = Intent(Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS)
                .apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
            context.startActivity(intent)
        }
    }

    fun openLocationSettings() {
        val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
            .apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }
        context.startActivity(intent)
    }

    private fun isGranted(permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    private fun hasAll(permissions: Array<String>): Boolean =
        permissions.all { isGranted(it) }
}