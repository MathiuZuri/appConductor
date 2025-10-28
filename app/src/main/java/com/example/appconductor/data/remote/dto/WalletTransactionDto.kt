package com.example.appconductor.data.remote.dto

/**
 * DTO genérico de transacción de wallet del conductor (lado app).
 * Si decides persistir en Neon usando "DetallePago" u otra tabla,
 * harás el mapeo correspondiente en el RemoteDataSource.
 */
data class WalletTransactionDto(
    val idTx: String? = null,
    val montoCents: Long,
    val tipo: String,            // "INGRESO" | "EGRESO"
    val origen: String,          // "ARDUINO" | "TRANSFERENCIA" | "MANUAL"
    val estado: String = "PENDIENTE",
    val referenciaExt: String? = null,
    val fechaMillis: Long,
    val idempotencyKey: String? = null
)