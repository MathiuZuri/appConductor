package com.example.appconductor.data.ejecucionRuta

import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class RutaEjecucionLocalDataSource @Inject constructor(
    private val dao: RutaEjecucionDao
) {
    suspend fun upsert(entity: RutaEjecucionEntity) = dao.upsert(entity)
    suspend fun upsertAll(list: List<RutaEjecucionEntity>) = dao.upsertAll(list)
    fun observe(localId: Long): Flow<RutaEjecucionEntity?> = dao.observeByLocalId(localId)
    suspend fun getActive(microBusRemoteId: Int) = dao.getActiveByMicroBus(microBusRemoteId)
    suspend fun finish(localId: Long, endMillis: Long) = dao.markFinished(localId, endMillis)
    suspend fun markSynced(ids: List<Long>, value: Boolean) = dao.markSynced(ids, value)
}