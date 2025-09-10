package com.example.loanvip.shared

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform