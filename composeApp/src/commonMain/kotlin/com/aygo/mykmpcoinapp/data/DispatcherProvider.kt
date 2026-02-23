package com.aygo.mykmpcoinapp.data

import kotlinx.coroutines.CoroutineDispatcher

interface DispatcherProvider {
    val main: CoroutineDispatcher
    val io: CoroutineDispatcher
}

expect fun getDispatcherProvider(): DispatcherProvider