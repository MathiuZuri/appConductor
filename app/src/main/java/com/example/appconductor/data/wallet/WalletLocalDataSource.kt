package com.example.appconductor.data.wallet

import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class WalletLocalDataSource @Inject constructor(
    private val dao: WalletDao
) {
    fun observeWallet(): Flow<WalletEntity?> = dao.observeWallet()
    suspend fun upsertWallet(wallet: WalletEntity) = dao.upsertWallet(wallet)
    suspend fun upsertTx(tx: WalletTransactionEntity) = dao.upsertTx(tx)
    suspend fun listTx(walletId: Long, limit: Int, offset: Int) = dao.listTx(walletId, limit, offset)
    suspend fun pendingTx(limit: Int) = dao.pendingTx(limit)
    suspend fun markSynced(ids: List<Long>) = dao.markTxSynced(ids)
    suspend fun updateBalance(walletId: Long, newBalance: Long) = dao.updateBalance(walletId, newBalance)
}