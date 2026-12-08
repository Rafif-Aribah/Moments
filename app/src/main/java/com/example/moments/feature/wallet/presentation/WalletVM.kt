package com.example.moments.feature.wallet.presentation

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moments.feature.wallet.models.BanksModel
import com.example.moments.feature.wallet.repositories.WalletRepository
import com.example.priv_starter.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

sealed interface WalletState{
    data object Loading : WalletState
    data class Success(val result: BanksModel) : WalletState
    data class Error(@StringRes val message: Int) : WalletState
}

class WalletViewModel(private val repo: WalletRepository) : ViewModel() {
    private val _state = MutableStateFlow<WalletState>(WalletState.Loading)
    val state: StateFlow<WalletState> = _state.asStateFlow()

    init { load() }

    fun load() {
        _state.value = WalletState.Loading
        viewModelScope.launch {
            _state.value = try {
                WalletState.Success(repo.getBank())
            }  catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                WalletState.Error(R.string.error_network)
            } catch (e: Exception) {
                WalletState.Error(R.string.error_generic)
            }
        }
    }
}