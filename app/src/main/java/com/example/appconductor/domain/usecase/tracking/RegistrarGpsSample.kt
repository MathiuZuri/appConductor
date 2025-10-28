package com.example.appconductor.domain.usecase.tracking

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.core.common.TimeProvider
import com.example.appconductor.core.tracking.GpsSample
import com.example.appconductor.core.tracking.TrackerStateStore
import com.example.appconductor.data.registroGps.RegistroGpsEntity
import com.example.appconductor.data.registroGps.RegistroGpsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.util.Locale
import javax.inject.Inject

class RegistrarGpsSample @Inject constructor(
    private val gpsRepo: RegistroGpsRepository,
    private val trackerState: TrackerStateStore,
    private val time: TimeProvider,
    private val dispatchers: DispatchersProvider
) {
    private fun Double.format6(): String = String.format(Locale.US, "%.6f", this)

    suspend operator fun invoke(sample: GpsSample): Long = withContext(dispatchers.io) {
        val ejecLocalId = trackerState.ejecucionLocalId.first()
        val microId = trackerState.microId.first() ?: 0  // si tu store usa otro nombre, ajústalo

        val entity = RegistroGpsEntity(
            localId = 0L,
            remoteId = null,
            microBusRemoteId = microId,
            ejecucionLocalId = ejecLocalId,
            timestampMillis = sample.tsMillis,
            latitudText = sample.lat?.format6(),
            longitudText = sample.lon?.format6(),
            geomText = null,
            velocidadMS = sample.speedMS,
            synced = false,
            createdAtMillis = time.nowMillis(),
            updatedAtMillis = time.nowMillis()
        )
        gpsRepo.insertSample(entity) // <- nombre correcto del repo
    }
}