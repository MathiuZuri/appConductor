package com.example.appconductor.domain.usecase.llegada

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.core.common.TimeProvider
import com.example.appconductor.data.registroLlegada.RegistroLlegadaEntity
import com.example.appconductor.data.registroLlegada.RegistroLlegadaRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MarcarLlegada @Inject constructor(
    private val repo: RegistroLlegadaRepository,
    private val time: TimeProvider,
    private val dispatchers: DispatchersProvider
) {
    /**
     * Crea un registro de llegada y encola para sync.
     * Devuelve el localId (Long) del registro creado/actualizado.
     */
    suspend operator fun invoke(
        puntoRutaRemoteId: Int,
        registroGpsLocalId: Long?,
        registroGpsRemoteId: Int?,
        ejecucionLocalId: Long?,
        microBusRemoteId: Int?
    ): Long = withContext(dispatchers.io) {
        val entity = RegistroLlegadaEntity(
            localId = 0L,
            remoteId = null,
            puntoRutaRemoteId = puntoRutaRemoteId,
            registroGpsRemoteId = registroGpsRemoteId,
            registroGpsLocalId = registroGpsLocalId,
            estado = true,
            horaLlegadaMillis = time.nowMillis(),
            latitudText = null,
            longitudText = null,
            ejecucionLocalId = ejecucionLocalId,
            microBusRemoteId = microBusRemoteId,
            synced = false
        )
        // OJO: aquí llamamos a recordArrival, no a insert
        repo.recordArrival(entity)
    }
}