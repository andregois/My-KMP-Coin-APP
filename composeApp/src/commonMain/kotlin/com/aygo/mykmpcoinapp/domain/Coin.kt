package com.aygo.mykmpcoinapp.domain

data class Coin(
    val id: String,
    val name: String,
    val symbol: String,
    val rank: Int,
)

val coin1 = Coin(
    id = "1",
    name = "Litecoin",
    symbol = "LTC",
    rank = 1,
)

val coin2 = Coin(
    id = "2",
    name = "DogCoin",
    symbol = "DOG",
    rank = 2,

)
val coin3 = Coin(
    id = "3",
    name = "Bitcoin",
    symbol = "BTC",
    rank = 3,

)