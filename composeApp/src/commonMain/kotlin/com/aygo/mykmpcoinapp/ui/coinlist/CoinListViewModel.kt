package com.aygo.mykmpcoinapp.ui.coinlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aygo.mykmpcoinapp.domain.Coin
import com.aygo.mykmpcoinapp.domain.repository.CoinRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CoinListViewModel(
    private val coinRepository: CoinRepository
) : ViewModel() {

    private val _coinListUiState = MutableStateFlow<CoinUiState>(CoinUiState.Loading)
    val coinListUiState = _coinListUiState.asStateFlow()

    init {
        fetchCoins()
    }

    private fun fetchCoins() {
        viewModelScope.launch {
            try {
                val coins = coinRepository.getAllCoins()
                _coinListUiState.update { CoinUiState.Success(coins) }

            } catch (e: Throwable) {
                _coinListUiState.value = CoinUiState.Error
            }
        }
    }

    fun retry() = fetchCoins()

    sealed interface CoinUiState {
        object Loading : CoinUiState
        data class Success(val coins: List<Coin>) : CoinUiState
        object Error : CoinUiState
    }

}