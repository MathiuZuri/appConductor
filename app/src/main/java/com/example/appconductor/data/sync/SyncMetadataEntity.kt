package com.example.appconductor.data.sync

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "sync_metadata")
data class SyncMetadataEntity(
    @PrimaryKey
    @ColumnInfo(name = "meta_key")
    val metaKey: String,                 // antes: key
    val value: String? = null,
    val updatedAtMillis: Long = System.currentTimeMillis()
)