package com.example.appconductor.data.registroLlegada

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Mapea a "HistorialNavegacion" en Neon.
 * Guardamos hora/posición de llegada de forma denormalizada para UI rápida.
 */
@Entity(
    tableName = "registro_llegada_local",
    indices = [
        Index(value = ["remoteId"], unique = true),
        Index(value = ["puntoRutaRemoteId"]),
        Index(value = ["registroGpsRemoteId"]),
        Index(value = ["ejecucionLocalId"]),
        Index(value = ["microBusRemoteId"])
    ]
)
data class RegistroLlegadaEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0L,
    val remoteId: Int? = null,                // Neon: "idHistorialNavegacion"
    val puntoRutaRemoteId: Int,               // Neon: "puntoRuta_idPuntoRuta"
    val registroGpsRemoteId: Int? = null,     // Neon: "registroGps_idRegistroGps" (si ya sincronizó)
    val registroGpsLocalId: Long? = null,     // vínculo local al GPS que marcó la llegada
    val estado: Boolean? = true,              // Neon: "estado"
    // Datos denormalizados para la UI:
    val horaLlegadaMillis: Long? = null,      // derivado desde RegistroGps.timestamp
    val latitudText: String? = null,
    val longitudText: String? = null,
    // Contexto:
    val ejecucionLocalId: Long? = null,
    val microBusRemoteId: Int? = null,
    val synced: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)