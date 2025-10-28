package com.example.appconductor.data.registroLlegada

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RegistroLlegadaDao {

    @Upsert
    suspend fun upsert(entity: RegistroLlegadaEntity): Long

    @Upsert
    suspend fun upsertAll(list: List<RegistroLlegadaEntity>): List<Long>

    @Query("""
        SELECT * FROM registro_llegada_local
        WHERE ejecucionLocalId = :ejecucionLocalId
        ORDER BY CASE WHEN horaLlegadaMillis IS NULL THEN 1 ELSE 0 END,
         horaLlegadaMillis ASC,
         localId ASC
    """)
    fun observeByEjecucion(ejecucionLocalId: Long): Flow<List<RegistroLlegadaEntity>>

    @Query("""
        SELECT * FROM registro_llegada_local
        WHERE synced = 0
        ORDER BY createdAtMillis ASC
        LIMIT :limit
    """)
    suspend fun pendingForSync(limit: Int): List<RegistroLlegadaEntity>

    @Query("""
        UPDATE registro_llegada_local
        SET synced = 1, updatedAtMillis = :nowMillis, remoteId = COALESCE(:remoteId, remoteId), registroGpsRemoteId = COALESCE(:gpsRemoteId, registroGpsRemoteId)
        WHERE localId = :localId
    """)
    suspend fun markSynced(localId: Long, remoteId: Int?, gpsRemoteId: Int?, nowMillis: Long = System.currentTimeMillis())
}