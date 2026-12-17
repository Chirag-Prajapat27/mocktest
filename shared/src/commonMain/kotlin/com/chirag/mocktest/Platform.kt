package com.chirag.mocktest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
