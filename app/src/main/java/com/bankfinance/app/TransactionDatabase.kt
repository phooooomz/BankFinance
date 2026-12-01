package com.bankfinance.app

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class TransactionDatabase(context: Context) :
    SQLiteOpenHelper(context, "bank_finance.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE transactions (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                amount REAL NOT NULL,
                type TEXT NOT NULL,
                note TEXT,
                transaction_time INTEGER NOT NULL,
                fingerprint TEXT NOT NULL UNIQUE
            )
        """.trimIndent())
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // ยังไม่มีการเปลี่ยนโครงสร้างฐานข้อมูล
    }

    fun insertTransaction(
        amount: Double,
        type: String,
        note: String,
        transactionTime: Long,
        fingerprint: String
    ): Boolean {
        if (amount <= 0) return false
        if (type != "INCOME" && type != "EXPENSE") return false
        if (fingerprint.isBlank()) return false

        val values = ContentValues().apply {
            put("amount", amount)
            put("type", type)
            put("note", note)
            put("transaction_time", transactionTime)
            put("fingerprint", fingerprint)
        }

        val result = writableDatabase.insertWithOnConflict(
            "transactions",
            null,
            values,
            SQLiteDatabase.CONFLICT_IGNORE
        )

        return result != -1L
    }
}
