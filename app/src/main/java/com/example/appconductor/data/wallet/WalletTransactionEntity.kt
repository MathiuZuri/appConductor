package com.example.appconductor.data.wallet

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "wallet_tx_local",
    indices = [Index(value = ["walletId"]), Index(value = ["remoteId"], unique = true)]
)
data class WalletTransactionEntity(
    @PrimaryKey(autoGenerate = true) val txId: Long = 0L,
    val walletId: Long,
    val remoteId: Int? = null,
    val montoCents: Long,
    val tipo: String,           // 'INGRESO' | 'EGRESO'
    val origen: String,         // 'ARDUINO' | 'TRANSFERENCIA' | ...
    val estado: String = "PENDIENTE",
    val referenciaExt: String? = null,
    val fechaMillis: Long = System.currentTimeMillis(),
    val synced: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)