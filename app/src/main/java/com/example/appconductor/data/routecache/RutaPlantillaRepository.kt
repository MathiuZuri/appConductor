package com.example.appconductor.data.routecache

import com.example.appconductor.data.remote.dto.RutaPlantillaDto
import com.example.appconductor.data.remote.dto.PuntoRutaDto
import com.example.appconductor.data.remote.postgres.RutaPlantillaRemoteDataSource
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class RutaPlantillaRepository @Inject constructor(
    private val dao: RutaPlantillaDao,
    private val remote: RutaPlantillaRemoteDataSource
) {
    suspend fun save(entity: RutaPlantillaEntity) = dao.upsert(entity)
    fun observe(rutaRemoteId: Int): Flow<RutaPlantillaEntity?> = dao.observe(rutaRemoteId)
    suspend fun remove(rutaRemoteId: Int) = dao.delete(rutaRemoteId)

    /**
     * Pull desde Neon y actualización del cache local.
     * @return true si se guardó algo (existe remoto), false si no existe o falló.
     */
    suspend fun refresh(rutaRemoteId: Int): Boolean {
        val dto = remote.fetchRutaPlantilla(rutaRemoteId) ?: return false
        val entity = dto.toEntity()
        dao.upsert(entity)
        return true
    }
}

/* ---------- Mappers locales (DTO -> Entity) ---------- */

private fun RutaPlantillaDto.toEntity(): RutaPlantillaEntity =
    RutaPlantillaEntity(
        rutaRemoteId = ruta.idRutas,
        nombreRuta = ruta.nombreRuta,
        geom = ruta.geom,
        geomIda = ruta.geomIda,
        geomVuelta = ruta.geomVuelta,
        tiempoEstimadoTotalMin = ruta.tiempoEstimadoTotalMin,
        puntos = puntos.map { it.toCache() },
        updatedAtMillis = System.currentTimeMillis()
    )

private fun PuntoRutaDto.toCache(): PuntoRutaCache =
    PuntoRutaCache(
        idPuntoRutaRemoteId = idPuntoRuta,
        nombre = nombrePuntoRuta,
        orden = orden,
        latitudText = latitud,
        longitudText = longitud,
        geomText = geom,
        tiempoEstimadoMinDesdePrev = tiempoEstimadoMinutoDesdePrev,
        tipoSentidoRemoteId = tipoSentidoId,
        radioDeteccionM = radioDeteccionM
    )