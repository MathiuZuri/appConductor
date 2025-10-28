package com.example.appconductor.core.bluetooth

/**
 * Parsers simples para payloads BLE del Arduino.
 * Ejemplo de payload: "PAY:350" => 3.50 PEN en céntimos.
 */
object BleParsers {
    /** Devuelve monto en céntimos o null si inválido. */
    fun parsePaymentCents(payload: String): Long? {
        val trimmed = payload.trim()
        if (!trimmed.startsWith("PAY:", ignoreCase = true)) return null
        val raw = trimmed.substringAfter("PAY:", "").trim()
        return raw.toLongOrNull()
    }
}