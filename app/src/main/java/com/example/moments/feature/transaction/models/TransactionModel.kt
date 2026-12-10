package com.example.moments.feature.wallet.models

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TransactionType {INCOME, EXPENSE, TRANSFER_IN, TRANSFER_OUT}

@Entity
data class TransactionModel(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: TransactionType,
    val walletId: Long,
    val amount : Long,
    val notes: String? = null,
    val transferGroupId: String = "",
    val createdAt : Long = System.currentTimeMillis(),
)

val TransactionModel.balanceChange: Long
    get() = if (type == TransactionType.INCOME || type == TransactionType.TRANSFER_IN) amount else -amount

