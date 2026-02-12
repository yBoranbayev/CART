package com.project.cart.enums

enum class FuelType {
    GASOLINE,
    DIESEL,
    ELECTRIC,
    HYBRID,
    PLUG_IN_HYBRID;

    fun getDisplayName(): String {
        return when (this) {
            GASOLINE -> "Gasoline"
            DIESEL -> "Diesel"
            ELECTRIC -> "Electric"
            HYBRID -> "Hybrid"
            PLUG_IN_HYBRID -> "Plug-in Hybrid"
        }
    }
}