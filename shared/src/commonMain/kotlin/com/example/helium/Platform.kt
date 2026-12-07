package com.example.helium

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
