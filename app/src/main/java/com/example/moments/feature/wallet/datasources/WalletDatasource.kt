package com.example.moments.feature.wallet.datasources

import com.example.moments.core.path.bankCode
import com.example.moments.feature.wallet.models.BanksModel
import retrofit2.http.GET

interface WalletDatasource {
    @GET(bankCode) suspend fun getBank(): BanksModel
}