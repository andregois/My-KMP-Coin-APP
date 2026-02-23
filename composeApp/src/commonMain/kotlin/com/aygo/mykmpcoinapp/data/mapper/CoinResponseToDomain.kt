package com.aygo.mykmpcoinapp.data.mapper

import com.aygo.mykmpcoinapp.data.CoinResponse
import com.aygo.mykmpcoinapp.domain.Coin

fun CoinResponse.toDomain(): Coin {
    return Coin(
        id = id,
        name = name,
        symbol = symbol,
        rank = rank
    )
}