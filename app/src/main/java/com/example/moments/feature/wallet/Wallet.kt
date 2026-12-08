package com.example.moments.feature.wallet

import com.example.moments.feature.wallet.datasources.WalletDatasource
import com.example.moments.feature.wallet.presentation.WalletViewModel
import com.example.moments.feature.wallet.repositories.WalletRepository
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit

val walletModule = module {
    single { get<Retrofit>().create(WalletDatasource::class.java) }
    singleOf(::WalletRepository)
    viewModelOf(::WalletViewModel)
}