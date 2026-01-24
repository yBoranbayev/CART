package com.project.cart.enums

enum class ReminderType {
    DATE_BASED,
    MILEAGE_BASED,
    BOTH;

    fun getDisplayName(): String {
        return when (this) {
            DATE_BASED -> "Date Based"
            MILEAGE_BASED -> "Mileage Based"
            BOTH -> "Date & Mileage"
        }
    }
}