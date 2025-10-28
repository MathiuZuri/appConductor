package com.example.appconductor.domain.usecase.rutas

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.core.common.TimeProvider
import com.example.appconductor.core.tracking.TrackerStateStore
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionEntity
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject

class IniciarRuta @Inject constructor(
    private val repo: RutaEjecucionRepository,
    private val trackerState: TrackerStateStore,
    private val time: TimeProvider,
    private val dispatchers: DispatchersProvider
) {
    suspend operator fun invoke(
        rutasRemoteId: Int,
        microBusRemoteId: Int
    ): Long = withContext(dispatchers.io) {
        val now = time.nowMillis()
        val entity = RutaEjecucionEntity(
            localId = 0L,
            remoteId = null,
            rutasRemoteId = rutasRemoteId,
            microBusRemoteId = microBusRemoteId,
            fechaHoraInicioMillis = now,
            fechaHoraFinMillis = null,
            estadoEnCurso = true,
            proximoPunto = null,
            tiempoAproxProximoPuntoMin = null, // <-- nombre correcto del campo
            puntoAnterior = null,
            synced = false
        )
        val localId = repo.startOrResume(entity) // <-- método correcto del repo
        trackerState.setEnRuta(true)
        trackerState.setRutaRemoteId(rutasRemoteId)
        trackerState.setMicroBusRemoteId(microBusRemoteId)
        trackerState.setEjecucionLocalId(localId)
        localId
    }
}