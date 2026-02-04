package org.kukro.wheresnow

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
