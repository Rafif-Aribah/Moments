package com.example.moments.feature.wallet.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BanksModel(
    @SerialName("banks")
    val banks: List<Bank>
)