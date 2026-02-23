package com.aygo.mykmpcoinapp.domain.repository

import com.aygo.mykmpcoinapp.domain.Coin

interface CoinRepository {
    suspend fun getAllCoins(): List<Coin>
}