package com.example.appconductor.data.sync

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "sync_outbox",
    indices = [Index(value = ["processed", "createdAtMillis"])]
)
data class SyncOutboxEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val table: String,                   // "RegistroGps", "HistorialNavegacion", etc.
    val operation: String,               // "INSERT","UPDATE","DELETE"
    val payloadJson: String,
    val processed: Boolean = false,
    val retries: Int = 0,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)