package com.project.cart.enums

enum class ReceiptCategory {
    FUEL,
    MAINTENANCE,
    REPAIR,
    INSURANCE,
    REGISTRATION,
    PARKING,
    TOLL,
    CAR_WASH,
    PARTS,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            FUEL -> "Fuel"
            MAINTENANCE -> "Maintenance"
            REPAIR -> "Repair"
            INSURANCE -> "Insurance"
            REGISTRATION -> "Registration"
            PARKING -> "Parking"
            TOLL -> "Toll"
            CAR_WASH -> "Car Wash"
            PARTS -> "Parts"
            OTHER -> "Other"
        }
    }
}