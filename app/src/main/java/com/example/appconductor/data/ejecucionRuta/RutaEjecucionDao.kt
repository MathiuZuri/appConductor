package com.example.appconductor.data.ejecucionRuta

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RutaEjecucionDao {

    @Upsert
    suspend fun upsert(entity: RutaEjecucionEntity): Long

    @Upsert
    suspend fun upsertAll(entities: List<RutaEjecucionEntity>): List<Long>

    @Query("SELECT * FROM ruta_ejecucion_local WHERE localId = :localId LIMIT 1")
    fun observeByLocalId(localId: Long): Flow<RutaEjecucionEntity?>

    @Query("SELECT * FROM ruta_ejecucion_local WHERE remoteId = :remoteId LIMIT 1")
    suspend fun getByRemoteId(remoteId: Int): RutaEjecucionEntity?

    @Query("""
        SELECT * FROM ruta_ejecucion_local
        WHERE microBusRemoteId = :microBusId AND softDeleted = 0
        ORDER BY fechaHoraInicioMillis DESC
        LIMIT :limit OFFSET :offset
    """)
    suspend fun listByMicroBus(microBusId: Int, limit: Int, offset: Int): List<RutaEjecucionEntity>

    @Query("""
        SELECT * FROM ruta_ejecucion_local
        WHERE microBusRemoteId = :microBusId AND estadoEnCurso = 1 AND softDeleted = 0
        ORDER BY fechaHoraInicioMillis DESC
        LIMIT 1
    """)
    suspend fun getActiveByMicroBus(microBusId: Int): RutaEjecucionEntity?

    @Query("""
        UPDATE ruta_ejecucion_local
        SET estadoEnCurso = 0, fechaHoraFinMillis = :endMillis, updatedAtMillis = :nowMillis, synced = 0
        WHERE localId = :localId
    """)
    suspend fun markFinished(localId: Long, endMillis: Long, nowMillis: Long = System.currentTimeMillis())

    @Query("""
        UPDATE ruta_ejecucion_local SET synced = :synced, updatedAtMillis = :nowMillis
        WHERE localId IN (:ids)
    """)
    suspend fun markSynced(ids: List<Long>, synced: Boolean, nowMillis: Long = System.currentTimeMillis())
}