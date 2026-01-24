package com.project.cart.enums

enum class TransmissionType {
    MANUAL,
    AUTOMATIC,
    CVT,
    SEMI_AUTOMATIC,
    DCT; // Dual Clutch Transmission

    fun getDisplayName(): String {
        return when (this) {
            MANUAL -> "Manual"
            AUTOMATIC -> "Automatic"
            CVT -> "CVT"
            SEMI_AUTOMATIC -> "Semi-Automatic"
            DCT -> "DCT"
        }
    }
}