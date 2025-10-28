package com.example.appconductor.domain.usecase.wallet

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.core.common.TimeProvider
import com.example.appconductor.data.wallet.WalletTransactionEntity
import com.example.appconductor.data.wallet.WalletRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RegistrarPagoArduino @Inject constructor(
    private val walletRepo: WalletRepository,
    private val time: TimeProvider,
    private val dispatchers: DispatchersProvider
) {
    suspend operator fun invoke(
        walletId: Long,
        montoCents: Long,
        referenciaExt: String? = null
    ): Long = withContext(dispatchers.io) {
        val now = time.nowMillis()
        val entity = WalletTransactionEntity(
            txId = 0L,
            walletId = walletId,
            remoteId = null,
            montoCents = montoCents,
            tipo = "INGRESO",
            origen = "ARDUINO",
            estado = "PENDIENTE",
            referenciaExt = referenciaExt,
            fechaMillis = now,
            synced = false
        )
        walletRepo.addTx(entity) // <- nombre correcto del repo
    }
}