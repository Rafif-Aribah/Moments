package com.example.moments.feature.transaction.presentation.transfer

import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moments.core.state.CustomState
import com.example.moments.feature.transaction.repositories.TransactionRepository
import com.example.moments.feature.wallet.repositories.WalletRepository
import com.example.priv_starter.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TransferVM(
    private val repo: TransactionRepository,
    private val walletRepo: WalletRepository
): ViewModel() {
    val wallets = walletRepo.wallets.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _state = MutableStateFlow<CustomState<Unit>>(CustomState.Idle)
    val state: StateFlow<CustomState<Unit>> = _state.asStateFlow()

    fun transfer(
        fromWalletId: Long,
        toWalletId: Long,
        amount: Long,
        notes: String? = null
    ) {
        _state.value = CustomState.Loading
        viewModelScope.launch {
            _state.value = try {
                if (walletRepo.getWallet(fromWalletId).balance < amount) {
                    CustomState.Error(R.string.error_insufficient_balance)
                } else {
                    repo.transfer(fromWalletId, toWalletId, amount, notes)
                    CustomState.Success(Unit)
                }
            } catch (e: Exception) {
                CustomState.Error(R.string.error_generic)
            }
        }
    }
}