package com.example.moments.feature.wallet.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallets")
data class WalletModel(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val accountName: String,
    val balance: Long,
    val bankCode: String,
    val bankName: String,
    val last4: String,
    val addedAt: Long = System.currentTimeMillis()
)