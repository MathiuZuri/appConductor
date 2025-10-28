package com.example.appconductor.domain.model

data class Wallet(
    val walletId: Long,
    val balanceCents: Long,
    val moneda: String = "PEN",
    val updatedAtMillis: Long = System.currentTimeMillis()
)