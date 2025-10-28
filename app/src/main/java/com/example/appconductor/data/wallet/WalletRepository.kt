package com.example.appconductor.data.wallet

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class WalletRepository @Inject constructor(
    private val local: WalletLocalDataSource
) {
    fun observe(): Flow<WalletEntity?> = local.observeWallet()
    suspend fun ensureWallet(): Long = local.upsertWallet(WalletEntity())
    suspend fun addTx(tx: WalletTransactionEntity) = local.upsertTx(tx)
    suspend fun listTx(walletId: Long, limit: Int, offset: Int) = local.listTx(walletId, limit, offset)
    suspend fun getPending(limit: Int) = local.pendingTx(limit)
    suspend fun markSynced(ids: List<Long>) = local.markSynced(ids)
    suspend fun setBalance(walletId: Long, newBalance: Long) = local.updateBalance(walletId, newBalance)
}