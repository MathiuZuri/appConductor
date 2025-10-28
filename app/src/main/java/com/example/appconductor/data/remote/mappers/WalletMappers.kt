package com.example.appconductor.data.remote.mappers

import com.example.appconductor.data.remote.dto.WalletTransactionDto
import com.example.appconductor.data.wallet.WalletTransactionEntity

/**
 * Local -> remoto.
 * idTx: usamos remoteId si existe; si no, null (lo asignará el servidor).
 * idempotencyKey: si necesitas, constrúyelo en el RemoteDataSource (p.ej. "w:$walletId:tx:$txId").
 */
fun WalletTransactionEntity.toDto(
    idempotencyKey: String? = null
): WalletTransactionDto =
    WalletTransactionDto(
        idTx = remoteId?.toString(),
        montoCents = montoCents,
        tipo = tipo,
        origen = origen,
        estado = estado,
        referenciaExt = referenciaExt,
        fechaMillis = fechaMillis,
        idempotencyKey = idempotencyKey
    )

/**
 * Remoto -> local. Requiere walletId local para persistir.
 * remoteId: intentamos parsear idTx si es numérico; si no, lo dejamos null.
 */
fun WalletTransactionDto.toEntity(walletId: Long): WalletTransactionEntity =
    WalletTransactionEntity(
        txId = 0L,
        walletId = walletId,
        remoteId = idTx?.toIntOrNull(),
        montoCents = montoCents,
        tipo = tipo,
        origen = origen,
        estado = estado,
        referenciaExt = referenciaExt,
        fechaMillis = fechaMillis,
        synced = false
    )

/**
 * Útil para actualizar una fila local existente con datos del servidor.
 */
fun WalletTransactionDto.mergeInto(current: WalletTransactionEntity): WalletTransactionEntity =
    current.copy(
        remoteId = idTx?.toIntOrNull() ?: current.remoteId,
        montoCents = montoCents,
        tipo = tipo,
        origen = origen,
        estado = estado,
        referenciaExt = referenciaExt,
        fechaMillis = fechaMillis,
        updatedAtMillis = System.currentTimeMillis()
    )