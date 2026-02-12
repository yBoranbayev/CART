package com.project.cart.enums

enum class ExpenseCategory {
    FUEL,
    MAINTENANCE,
    INSURANCE,
    REPAIR,
    PARTS,
    CAR_WASH,
    PARKING,
    TOLL,
    REGISTRATION,
    TAX,
    LOAN_PAYMENT,
    LEASE_PAYMENT,
    TIRE,
    MODIFICATION,
    DETAILING,
    ROADSIDE_ASSISTANCE,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            FUEL -> "Fuel"
            MAINTENANCE -> "Maintenance"
            INSURANCE -> "Insurance"
            REPAIR -> "Repair"
            PARTS -> "Parts"
            CAR_WASH -> "Car Wash"
            PARKING -> "Parking"
            TOLL -> "Toll"
            REGISTRATION -> "Registration"
            TAX -> "Tax"
            LOAN_PAYMENT -> "Loan Payment"
            LEASE_PAYMENT -> "Lease Payment"
            TIRE -> "Tire"
            MODIFICATION -> "Modification"
            DETAILING -> "Detailing"
            ROADSIDE_ASSISTANCE -> "Roadside Assistance"
            OTHER -> "Other"
        }
    }

    fun getIcon(): String {
        return when (this) {
            FUEL -> "⛽"
            MAINTENANCE -> "🔧"
            INSURANCE -> "🛡️"
            REPAIR -> "🔨"
            PARTS -> "⚙️"
            CAR_WASH -> "🧼"
            PARKING -> "🅿️"
            TOLL -> "💰"
            REGISTRATION -> "📋"
            TAX -> "🏛️"
            LOAN_PAYMENT -> "🏦"
            LEASE_PAYMENT -> "📄"
            TIRE -> "🛞"
            MODIFICATION -> "✨"
            DETAILING -> "✨"
            ROADSIDE_ASSISTANCE -> "🚨"
            OTHER -> "📝"
        }
    }
}