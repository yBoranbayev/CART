package com.project.cart.enums

enum class Priority {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL;

    fun getDisplayName(): String {
        return when (this) {
            LOW -> "Low"
            MEDIUM -> "Medium"
            HIGH -> "High"
            CRITICAL -> "Critical"
        }
    }
}