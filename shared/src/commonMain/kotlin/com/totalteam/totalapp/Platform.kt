package com.totalteam.totalapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform