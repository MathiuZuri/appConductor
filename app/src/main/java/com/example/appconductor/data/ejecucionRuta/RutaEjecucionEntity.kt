package com.example.appconductor.data.ejecucionRuta

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "ruta_ejecucion_local",
    indices = [
        Index(value = ["remoteId"], unique = true),
        Index(value = ["rutasRemoteId"]),
        Index(value = ["microBusRemoteId"]),
        Index(value = ["estadoEnCurso"])
    ]
)
data class RutaEjecucionEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0L,
    val remoteId: Int? = null,                 // Neon: "idRutaEjecucion"
    val rutasRemoteId: Int? = null,            // Neon: "rutas_idRutas"
    val microBusRemoteId: Int? = null,         // Neon: "microBus_idMicroBus"
    val fechaHoraInicioMillis: Long? = null,   // Neon: "fechaHoraInicio" (TIMESTAMP)
    val fechaHoraFinMillis: Long? = null,      // Neon: "fechaHoraFin"
    val estadoEnCurso: Boolean? = null,        // Neon: "estado" (BOOLEAN)
    val proximoPunto: String? = null,          // Neon: "proximoPunto"
    val tiempoAproxProximoPuntoMin: Int? = null, // Neon: "tiempoAproximadoProximoPunto"
    val puntoAnterior: String? = null,         // Neon: "puntoAnterior"
    val synced: Boolean = false,
    val softDeleted: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)