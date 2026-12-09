package com.example.moments.core.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.moments.feature.wallet.datasources.WalletDao
import com.example.moments.feature.wallet.models.WalletModel
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

@Database(version = 1, exportSchema = true,
    entities = [WalletModel::class],
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun walletDao(): WalletDao
}

val databaseModule = module {
    single { Room.databaseBuilder(
        androidContext(),
        AppDatabase::class.java, "moments.db"
    ).build() }
}