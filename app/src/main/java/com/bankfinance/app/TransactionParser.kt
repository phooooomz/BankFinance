package com.bankfinance.app

data class ParsedTransaction(
    val amount: Double,
    val type: String,
    val note: String,
    val transactionTime: Long,
    val fingerprint: String
)

object TransactionParser {

    fun parse(
        amount: Double,
        type: String,
        note: String,
        transactionTime: Long,
        fingerprint: String
    ): ParsedTransaction? {

        if (amount <= 0) return null
        if (type != "INCOME" && type != "EXPENSE") return null
        if (fingerprint.isBlank()) return null

        return ParsedTransaction(
            amount = amount,
            type = type,
            note = note,
            transactionTime = transactionTime,
            fingerprint = fingerprint
        )
    }
}
