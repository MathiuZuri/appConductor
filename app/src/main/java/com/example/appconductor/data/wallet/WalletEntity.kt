package com.example.appconductor.data.wallet

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallet_local")
data class WalletEntity(
    @PrimaryKey(autoGenerate = true) val walletId: Long = 0L,
    val balanceCents: Long = 0L,
    val updatedAtMillis: Long = System.currentTimeMillis()
)