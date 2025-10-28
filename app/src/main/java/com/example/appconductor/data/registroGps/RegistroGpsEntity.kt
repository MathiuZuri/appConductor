package com.example.appconductor.data.registroGps

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "registro_gps_local",
    indices = [
        Index(value = ["remoteId"], unique = true),
        Index(value = ["microBusRemoteId", "timestampMillis"]),
        Index(value = ["ejecucionLocalId"])
    ]
)
data class RegistroGpsEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0L,
    val remoteId: Int? = null,                 // Neon: "idRegistroGps"
    val microBusRemoteId: Int,                 // Neon: "microBus_idMicroBus"
    val ejecucionLocalId: Long? = null,        // vínculo local a ejecución
    val timestampMillis: Long,                 // Neon: "timestamp" (TIMESTAMP)
    val latitudText: String? = null,           // Neon: TEXT
    val longitudText: String? = null,          // Neon: TEXT
    val geomText: String? = null,              // Neon: TEXT (GeoJSON u otro)
    val velocidadMS: Double? = null,           // Neon: NUMERIC(6,2)
    val synced: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)