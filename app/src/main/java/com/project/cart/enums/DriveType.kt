package com.project.cart.enums

enum class DriveType {
    FWD, // Front-Wheel Drive
    RWD, // Rear-Wheel Drive
    AWD, // All-Wheel Drive
    FOUR_WD; // Four-Wheel Drive

    fun getDisplayName(): String {
        return when (this) {
            FWD -> "FWD"
            RWD -> "RWD"
            AWD -> "AWD"
            FOUR_WD -> "4WD"
        }
    }
}