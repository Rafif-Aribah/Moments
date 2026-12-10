package com.example.moments.feature.wallet.models


import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BanksModel(
    @SerialName("banks")
    val banks: List<Bank>
)

data class Bank(
    @SerializedName("bank_code") val bankCode: String,
    @SerializedName("bank_name") val bankName: String,
    @SerializedName("category") val category: String,
    @SerializedName("effective_date") val effectiveDate: String,
    @SerializedName("note") val note: String?,
    @SerializedName("source_instrument") val sourceInstrument: String,
    @SerializedName("source_url") val sourceUrl: String
)