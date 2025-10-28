package com.example.appconductor.domain.model

data class WalletTransaction(
    val txId: Long,
    val remoteId: Int? = null,
    val montoCents: Long,
    val tipo: String,   // "INGRESO" | "EGRESO"
    val origen: String, // "ARDUINO" | "TRANSFERENCIA" | "MANUAL"
    val estado: String = "PENDIENTE",
    val referenciaExt: String? = null,
    val fechaMillis: Long = System.currentTimeMillis(),
    val idempotencyKey: String? = null
)