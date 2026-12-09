package com.example.moments.feature.wallet.datasources

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.moments.feature.wallet.models.WalletModel
import kotlinx.coroutines.flow.Flow

@Dao
interface WalletDao {
    @Query("select * from wallets order by balance desc")
    fun observeAll(): Flow<List<WalletModel>>

    @Query("select coalesce(sum(balance), 0) from wallets")
    fun observeTotal(): Flow<Long>

    @Insert suspend fun insert(wallet: WalletModel): Long
}