package com.example.appconductor.domain.usecase.rutas

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.data.routecache.RutaPlantillaRepository
import com.example.appconductor.domain.model.PuntoRuta
import com.example.appconductor.domain.model.RutaPlantilla
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CargarRutaPlantilla @Inject constructor(
    private val repo: RutaPlantillaRepository,
    private val dispatchers: DispatchersProvider
) {
    suspend operator fun invoke(rutaRemoteId: Int): RutaPlantilla? = withContext(dispatchers.io) {
        val cache = repo.observe(rutaRemoteId).first() ?: return@withContext null
        RutaPlantilla(
            rutaRemoteId = cache.rutaRemoteId,
            nombreRuta = cache.nombreRuta,
            geom = cache.geom,
            geomIda = cache.geomIda,
            geomVuelta = cache.geomVuelta,
            tiempoEstimadoTotalMin = cache.tiempoEstimadoTotalMin,
            puntos = cache.puntos.map {
                PuntoRuta(
                    idPuntoRutaRemoteId = it.idPuntoRutaRemoteId,
                    nombre = it.nombre,
                    orden = it.orden,
                    latitudText = it.latitudText,
                    longitudText = it.longitudText,
                    geomText = it.geomText,
                    tiempoEstimadoMinDesdePrev = it.tiempoEstimadoMinDesdePrev,
                    tipoSentidoRemoteId = it.tipoSentidoRemoteId,
                    radioDeteccionM = it.radioDeteccionM
                )
            }
        )
    }
}