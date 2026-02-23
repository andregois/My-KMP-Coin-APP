package com.aygo.mykmpcoinapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform