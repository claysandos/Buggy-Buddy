package com.example.buggy_buddy_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform