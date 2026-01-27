package com.jucode.kmpdatastore

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform