package com.example.appconductor.data.ejecucionRuta

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RutaEjecucionRepository @Inject constructor(
    private val local: RutaEjecucionLocalDataSource
) {
    suspend fun startOrResume(entity: RutaEjecucionEntity): Long = local.upsert(entity)
    fun observe(localId: Long): Flow<RutaEjecucionEntity?> = local.observe(localId)
    suspend fun activeForMicro(microBusRemoteId: Int) = local.getActive(microBusRemoteId)
    suspend fun finish(localId: Long, endMillis: Long) = local.finish(localId, endMillis)

    // Placeholders para sync:
    suspend fun markSynced(ids: List<Long>) = local.markSynced(ids, true)
}