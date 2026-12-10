package com.example.moments.feature.wallet.datasources

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.moments.feature.wallet.models.WalletModel
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WalletDao {
    @Query("select * from wallets order by balance desc")
    abstract fun observeAll(): Flow<List<WalletModel>>

    @Query("select coalesce(sum(balance), 0) from wallets")
    abstract fun observeTotal(): Flow<Long>

    @Query("select * from wallets where id = :id")
    abstract suspend fun getById(id: Long): WalletModel

    @Insert
    abstract suspend fun insert(wallet: WalletModel): Long
}