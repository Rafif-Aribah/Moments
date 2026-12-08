package com.example.moments.feature.wallet.repositories

import com.example.moments.feature.wallet.datasources.WalletDatasource

class WalletRepository(private val api: WalletDatasource) {
    suspend fun getBank() = api.getBank()
}