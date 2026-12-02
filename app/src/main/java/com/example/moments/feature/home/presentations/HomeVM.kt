package com.example.priv_starter.feature.home

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.priv_starter.R
import com.example.moments.feature.home.models.PostModel
import com.example.moments.feature.home.repositories.HomeRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val posts: List<PostModel>) : HomeUiState
    data class Error(@StringRes val message: Int) : HomeUiState
}

class HomeViewModel(private val repo: HomeRepository) : ViewModel() {
    private val _state = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init { load() }

    fun load() {
        _state.value = HomeUiState.Loading
        viewModelScope.launch {
            _state.value = try {
                HomeUiState.Success(repo.posts())
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                HomeUiState.Error(R.string.error_network)
            } catch (e: Exception) {
                HomeUiState.Error(R.string.error_generic)
            }
        }
    }
}