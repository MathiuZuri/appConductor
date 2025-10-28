package com.example.appconductor.core.bluetooth

import android.bluetooth.*
import android.bluetooth.le.*
import android.content.Context
import android.os.Build
import android.os.ParcelUuid
import androidx.annotation.RequiresPermission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Esqueleto de BLE Manager:
 * - Escanea por servicio esperado
 * - Se conecta y escucha characteristic de pagos
 * - Emite eventos de texto (payload) para que la capa superior los parsee
 *
 * Completa los UUIDs de tu Arduino.
 */
@Singleton
class ArduinoBleManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    // TODO: reemplaza con tus UUID reales
    private val SERVICE_UUID = ParcelUuid.fromString("0000aaaa-0000-1000-8000-00805f9b34fb")
    private val CHAR_UUID    = java.util.UUID.fromString("0000aaab-0000-1000-8000-00805f9b34fb")

    private val adapter: BluetoothAdapter? get() =
        (context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager)?.adapter

    private var scanner: BluetoothLeScanner? = null
    private var gatt: BluetoothGatt? = null

    private val scanning = AtomicBoolean(false)
    private val _events = MutableSharedFlow<String>(replay = 0, extraBufferCapacity = 16, onBufferOverflow = BufferOverflow.DROP_OLDEST)
    val events: SharedFlow<String> = _events

    @RequiresPermission(allOf = [
        android.Manifest.permission.BLUETOOTH_SCAN,
        android.Manifest.permission.BLUETOOTH_CONNECT
    ])
    fun startScan() {
        if (scanning.getAndSet(true)) return
        val sc = adapter?.bluetoothLeScanner ?: return
        scanner = sc

        val filters = listOf(ScanFilter.Builder().setServiceUuid(SERVICE_UUID).build())
        val settings = ScanSettings.Builder()
            .setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY)
            .build()

        sc.startScan(filters, settings, scanCallback)
    }

    @RequiresPermission(android.Manifest.permission.BLUETOOTH_SCAN)
    fun stopScan() {
        if (!scanning.getAndSet(false)) return
        scanner?.stopScan(scanCallback)
    }

    @RequiresPermission(android.Manifest.permission.BLUETOOTH_CONNECT)
    private fun connect(device: BluetoothDevice) {
        gatt?.close()
        gatt = device.connectGatt(context, false, gattCallback)
    }

    @RequiresPermission(android.Manifest.permission.BLUETOOTH_CONNECT)
    fun disconnect() {
        gatt?.close()
        gatt = null
    }

    private val scanCallback = object : ScanCallback() {
        @RequiresPermission(android.Manifest.permission.BLUETOOTH_CONNECT)
        override fun onScanResult(callbackType: Int, result: ScanResult) {
            val dev = result.device ?: return
            // Primer match, conectamos y paramos el scan
            //stopScan()
            connect(dev)
        }
    }

    private val gattCallback = object : BluetoothGattCallback() {
        @RequiresPermission(android.Manifest.permission.BLUETOOTH_CONNECT)
        override fun onConnectionStateChange(gatt: BluetoothGatt, status: Int, newState: Int) {
            if (newState == BluetoothProfile.STATE_CONNECTED) {
                gatt.discoverServices()
            } else if (newState == BluetoothProfile.STATE_DISCONNECTED) {
                this@ArduinoBleManager.gatt?.close()
                this@ArduinoBleManager.gatt = null
            }
        }

        @RequiresPermission(android.Manifest.permission.BLUETOOTH_CONNECT)
        override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {
            val svc = gatt.getService(SERVICE_UUID.uuid) ?: return
            val ch  = svc.getCharacteristic(CHAR_UUID) ?: return
            gatt.setCharacteristicNotification(ch, true)
            val desc = ch.getDescriptor(CLIENT_CHAR_CONFIG_UUID) ?: return
            desc.value = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
            gatt.writeDescriptor(desc)
        }

        override fun onCharacteristicChanged(
            gatt: BluetoothGatt,
            characteristic: BluetoothGattCharacteristic
        ) {
            if (characteristic.uuid == CHAR_UUID) {
                val payload = characteristic.value?.toString(Charsets.UTF_8) ?: return
                _events.tryEmit(payload)
            }
        }
    }

    companion object {
        val CLIENT_CHAR_CONFIG_UUID: java.util.UUID =
            java.util.UUID.fromString("00002902-0000-1000-8000-00805f9b34fb")
    }
}