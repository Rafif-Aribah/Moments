package com.example.moments.feature.wallet.presentation.detail_wallet

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moments.core.state.CustomState
import com.example.moments.feature.wallet.models.BanksModel
import com.example.moments.feature.wallet.models.WalletModel
import com.example.moments.feature.wallet.repositories.WalletRepository
import com.example.priv_starter.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException


class DetailWalletVM(private val repo: WalletRepository): ViewModel() {
    private val _state = MutableStateFlow<CustomState<WalletModel>>(CustomState.Loading)
    val state: StateFlow<CustomState<WalletModel>> = _state.asStateFlow()

    fun getWallet(walletId: Long) {
        _state.value = CustomState.Loading
        viewModelScope.launch {
            _state.value = try {
                CustomState.Success(repo.getWallet(walletId))
            }  catch (e: Exception) {
                CustomState.Error(R.string.error_generic)
            }
        }
    }
}