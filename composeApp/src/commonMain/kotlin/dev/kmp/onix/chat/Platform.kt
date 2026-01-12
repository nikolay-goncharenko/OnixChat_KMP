package dev.kmp.onix.chat

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform