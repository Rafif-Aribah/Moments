package com.example.moments.feature.wallet.presentation.wallet

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moments.core.state.CustomState
import com.example.moments.feature.wallet.models.Bank
import com.example.moments.feature.wallet.models.BanksModel
import com.example.moments.feature.wallet.models.WalletModel
import com.example.moments.feature.wallet.repositories.WalletRepository
import com.example.priv_starter.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.IOException

class WalletViewModel(private val repo: WalletRepository) : ViewModel() {
    private val _state = MutableStateFlow<CustomState<BanksModel>>(CustomState.Loading)
    val state: StateFlow<CustomState<BanksModel>> = _state.asStateFlow()

    init { load() }

    val wallets = repo.wallets
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val total = repo.total
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0L)

    fun addWallet(name: String, balance: Long, last4: String, bank: Bank) {
        if (name.isBlank() || balance < 0 || last4.length != 4) return
        viewModelScope.launch {
            repo.addWallet(
                WalletModel(accountName = name, bankCode = bank.bankCode, bankName = bank.bankName, last4 = last4, balance = balance)
            )
        }
    }

    fun load() {
        _state.value = CustomState.Loading
        viewModelScope.launch {
            _state.value = try {
                CustomState.Success(repo.getBank())
            } catch (e: IOException) {
                CustomState.Error(R.string.error_network)
            } catch (e: Exception) {
                CustomState.Error(R.string.error_generic)
            }
        }
    }
}