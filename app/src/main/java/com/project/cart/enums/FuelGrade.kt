package com.project.cart.enums

enum class FuelGrade {
    REGULAR,
    MIDGRADE,
    PREMIUM,
    DIESEL,
    E85,
    ELECTRIC;

    fun getDisplayName(): String {
        return when (this) {
            REGULAR -> "Regular"
            MIDGRADE -> "Midgrade"
            PREMIUM -> "Premium"
            DIESEL -> "Diesel"
            E85 -> "E85"
            ELECTRIC -> "Electric"
        }
    }
}