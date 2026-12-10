package com.example.moments.feature.transaction

import com.example.moments.core.data.AppDatabase
import com.example.moments.feature.transaction.repositories.TransactionRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val transactionModule = module {
    single { get<AppDatabase>().transactionDao() }
    singleOf(::TransactionRepository)
}