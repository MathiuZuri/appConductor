package com.example.appconductor.data.sync

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface SyncOutboxDao {

    @Upsert
    suspend fun upsert(item: SyncOutboxEntity): Long

    @Query("""
        SELECT * FROM sync_outbox
        WHERE processed = 0
        ORDER BY createdAtMillis ASC
        LIMIT :limit
    """)
    suspend fun nextBatch(limit: Int): List<SyncOutboxEntity>

    @Query("""
        UPDATE sync_outbox
        SET processed = 1, updatedAtMillis = :nowMillis
        WHERE id IN (:ids)
    """)
    suspend fun markProcessed(ids: List<Long>, nowMillis: Long = System.currentTimeMillis())

    @Query("""
        UPDATE sync_outbox
        SET retries = retries + 1, updatedAtMillis = :nowMillis
        WHERE id = :id
    """)
    suspend fun incRetries(id: Long, nowMillis: Long = System.currentTimeMillis())
}