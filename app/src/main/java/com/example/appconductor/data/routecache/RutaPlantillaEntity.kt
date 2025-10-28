package com.example.appconductor.data.routecache

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Entity(tableName = "ruta_plantilla_cache")
data class RutaPlantillaEntity(
    @PrimaryKey val rutaRemoteId: Int,        // "Rutas"."idRutas"
    val nombreRuta: String? = null,
    val geom: String? = null,                 // GeoJSON (LineString)
    val geomIda: String? = null,
    val geomVuelta: String? = null,
    val tiempoEstimadoTotalMin: Int? = null,
    val puntos: List<PuntoRutaCache> = emptyList(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Serializable
data class PuntoRutaCache(
    val idPuntoRutaRemoteId: Int,
    val nombre: String? = null,
    val orden: Int? = null,
    val latitudText: String? = null,
    val longitudText: String? = null,
    val geomText: String? = null,             // GeoJSON Point (string)
    val tiempoEstimadoMinDesdePrev: Int? = null,
    val tipoSentidoRemoteId: Int? = null,
    val radioDeteccionM: Int? = null
)