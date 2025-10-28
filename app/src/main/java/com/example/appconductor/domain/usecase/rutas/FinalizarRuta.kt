package com.example.appconductor.domain.usecase.rutas

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.core.common.TimeProvider
import com.example.appconductor.core.tracking.TrackerStateStore
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FinalizarRuta @Inject constructor(
    private val repo: RutaEjecucionRepository,
    private val trackerState: TrackerStateStore,
    private val time: TimeProvider,
    private val dispatchers: DispatchersProvider
) {
    suspend operator fun invoke(ejecucionLocalId: Long) = withContext(dispatchers.io) {
        val now = time.nowMillis()
        repo.finish(ejecucionLocalId, now)   // <-- aquí el nombre correcto
        trackerState.setEnRuta(false)
        trackerState.setEjecucionLocalId(null)
    }
}