package com.example.moments.core.state

import androidx.annotation.StringRes

sealed interface CustomState<out T> {
    data object Idle : CustomState<Nothing>
    data object Loading : CustomState<Nothing>
    data class Success<T>(val result: T) : CustomState<T>
    data class Error(@StringRes val message: Int) : CustomState<Nothing>
}