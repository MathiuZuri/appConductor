package com.example.appconductor.data.registroLlegada

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class RegistroLlegadaRepository @Inject constructor(
    private val local: RegistroLlegadaLocalDataSource
) {
    suspend fun recordArrival(entity: RegistroLlegadaEntity) = local.upsert(entity)
    fun observeArrivals(ejecucionLocalId: Long): Flow<List<RegistroLlegadaEntity>> =
        local.observeByEjecucion(ejecucionLocalId)

    suspend fun getPending(limit: Int) = local.pendingForSync(limit)
    suspend fun markSynced(localId: Long, remoteId: Int?, gpsRemoteId: Int?) =
        local.markSynced(localId, remoteId, gpsRemoteId)
}