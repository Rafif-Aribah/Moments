package com.example.moments.feature.wallet.repositories

import com.example.moments.feature.wallet.datasources.WalletDao
import com.example.moments.feature.wallet.datasources.WalletDatasource
import com.example.moments.feature.wallet.models.WalletModel

class WalletRepository(
    private val api: WalletDatasource,
    private val dao: WalletDao
) {
    suspend fun getBank() = api.getBank()
    val wallets = dao.observeAll()
    val total = dao.observeTotal()
    suspend fun getWallet(id: Long) = dao.getById(id)
    suspend fun addWallet(wallet: WalletModel) = dao.insert(wallet)
}