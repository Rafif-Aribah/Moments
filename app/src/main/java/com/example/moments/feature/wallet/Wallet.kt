package com.example.moments.feature.wallet

import androidx.room.Room
import com.example.moments.core.data.AppDatabase
import com.example.moments.feature.wallet.datasources.WalletDatasource
import com.example.moments.feature.wallet.presentation.detail_wallet.DetailWalletVM
import com.example.moments.feature.wallet.presentation.wallet.WalletViewModel
import com.example.moments.feature.wallet.repositories.WalletRepository
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.Retrofit

val walletModule = module {
    single { get<Retrofit>().create(WalletDatasource::class.java) }
    single { get<AppDatabase>().walletDao() }
    singleOf(::WalletRepository)
    viewModelOf(::WalletViewModel)
    viewModelOf(::DetailWalletVM)
}