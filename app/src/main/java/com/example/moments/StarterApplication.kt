package com.example.moments

import android.app.Application
import com.example.moments.core.data.databaseModule
import com.example.moments.core.networkModule
import com.example.moments.feature.home.homeModule
import com.example.moments.feature.transaction.transactionModule
import com.example.moments.feature.wallet.walletModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class StarterApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StarterApplication)
            modules(
                networkModule, databaseModule, homeModule, walletModule,
                transactionModule
            )
        }
    }
}