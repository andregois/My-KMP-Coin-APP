package com.aygo.mykmpcoinapp.data.repository

import com.aygo.mykmpcoinapp.data.ApiClient
import com.aygo.mykmpcoinapp.data.DispatcherProvider
import com.aygo.mykmpcoinapp.data.mapper.toDomain
import com.aygo.mykmpcoinapp.domain.Coin
import com.aygo.mykmpcoinapp.domain.repository.CoinRepository
import kotlinx.coroutines.withContext

class CoinRepositoryImpl(
    private val apiClient: ApiClient,
    private val dispatcherProvider: DispatcherProvider
) : CoinRepository {
    override suspend fun getAllCoins(): List<Coin> {
        return withContext(dispatcherProvider.io) {
            try {
                apiClient.getCoins().map {
                    it.toDomain()
                }
            } catch (e: Throwable) {
                throw e
            }
        }
    }
}
