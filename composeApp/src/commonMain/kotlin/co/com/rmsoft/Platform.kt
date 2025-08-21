package co.com.rmsoft

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform