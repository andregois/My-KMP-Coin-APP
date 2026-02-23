package com.aygo.mykmpcoinapp.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json


class ApiClient {
    private val client= HttpClient{
        install(ContentNegotiation){
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                }
            )

        }

    }

    suspend fun getCoins(): List<CoinResponse>{
        return client.get("https://api.coinpaprika.com/v1/coins").body()
    }
}