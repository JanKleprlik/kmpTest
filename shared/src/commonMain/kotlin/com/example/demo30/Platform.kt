package com.example.demo30

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform