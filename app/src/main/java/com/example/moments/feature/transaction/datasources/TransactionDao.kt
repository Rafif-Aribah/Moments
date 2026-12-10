package com.example.moments.feature.transaction.datasources

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.moments.feature.wallet.models.TransactionModel
import com.example.moments.feature.wallet.models.TransactionType
import com.example.moments.feature.wallet.models.balanceChange
import java.util.UUID

@Dao
abstract class TransactionDao {

    @Insert
    abstract suspend fun insert(transaction: TransactionModel)

    @Query("update wallets set balance = balance + :amount where id = :walletId")
    abstract suspend fun updateBalance(walletId: Long, amount: Long)

    @Transaction
    open suspend fun record(transaction: TransactionModel) {
        insert(transaction)
        updateBalance(transaction.walletId, transaction.balanceChange)
    }

    @Transaction
    open suspend fun transfer(from: Long, to: Long, amount: Long, notes: String? = null) {
        val groupId = UUID.randomUUID().toString()

        record(TransactionModel(walletId = from, type = TransactionType.TRANSFER_OUT,
            amount = amount, notes = notes, transferGroupId = groupId))
        record(TransactionModel(walletId = to, type = TransactionType.TRANSFER_IN,
            amount = amount, notes = notes, transferGroupId = groupId))
    }
}