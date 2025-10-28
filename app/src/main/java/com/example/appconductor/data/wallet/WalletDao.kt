package com.example.appconductor.data.wallet

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface WalletDao {

    @Upsert
    suspend fun upsertWallet(wallet: WalletEntity): Long

    @Upsert
    suspend fun upsertTx(tx: WalletTransactionEntity): Long

    @Query("SELECT * FROM wallet_local LIMIT 1")
    fun observeWallet(): Flow<WalletEntity?>

    @Query("SELECT * FROM wallet_tx_local WHERE walletId = :walletId ORDER BY fechaMillis DESC LIMIT :limit OFFSET :offset")
    suspend fun listTx(walletId: Long, limit: Int, offset: Int): List<WalletTransactionEntity>

    @Query("""
        SELECT * FROM wallet_tx_local
        WHERE synced = 0
        ORDER BY createdAtMillis ASC
        LIMIT :limit
    """)
    suspend fun pendingTx(limit: Int): List<WalletTransactionEntity>

    @Query("""
        UPDATE wallet_tx_local
        SET synced = 1, updatedAtMillis = :nowMillis
        WHERE txId IN (:ids)
    """)
    suspend fun markTxSynced(ids: List<Long>, nowMillis: Long = System.currentTimeMillis())

    @Query("""
        UPDATE wallet_local SET balanceCents = :newBalance, updatedAtMillis = :nowMillis
        WHERE walletId = :walletId
    """)
    suspend fun updateBalance(walletId: Long, newBalance: Long, nowMillis: Long = System.currentTimeMillis())
}