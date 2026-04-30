package com.bttrsignal.sandbox

class KotlinHelper(private val service: UserService) {
    fun activeNames(): List<String> {
        return service.listActive().map { it.name }
    }

    fun firstActive(): String? {
        return activeNames().firstOrNull()
    }
}
