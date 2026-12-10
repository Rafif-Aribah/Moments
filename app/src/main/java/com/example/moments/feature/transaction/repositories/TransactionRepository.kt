package com.example.moments.feature.transaction.repositories

import com.example.moments.feature.transaction.datasources.TransactionDao
import com.example.moments.feature.wallet.models.TransactionModel
import com.example.moments.feature.wallet.models.TransactionType


class TransactionRepository(private val dao: TransactionDao) {

    private suspend fun add(walletId: Long, type: TransactionType, amount: Long, notes: String?) {
        require(amount > 0) { "Jumlah harus lebih dari 0" }
        dao.record(
            TransactionModel(
                type = type,
                walletId = walletId,
                amount = amount,
                notes = notes
            )
        )
    }

    suspend fun addIncome(walletId: Long, amount: Long, notes: String? = null) =
        add(walletId, TransactionType.INCOME, amount, notes)

    suspend fun addExpense(walletId: Long, amount: Long, notes: String? = null) =
        add(walletId, TransactionType.EXPENSE, amount, notes)

    suspend fun transfer(fromWalletId: Long, toWalletId: Long, amount: Long, notes: String? = null) {
        require(amount > 0) { "Jumlah harus lebih dari 0" }
        require(fromWalletId != toWalletId) { "Dompet asal dan tujuan tidak boleh sama" }
        dao.transfer(fromWalletId, toWalletId, amount, notes)
    }
}