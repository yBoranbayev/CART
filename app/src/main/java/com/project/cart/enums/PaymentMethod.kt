package com.project.cart.enums

enum class PaymentMethod {
    CASH,
    CREDIT_CARD,
    DEBIT_CARD,
    MOBILE_PAYMENT,
    FUEL_CARD,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            CASH -> "Cash"
            CREDIT_CARD -> "Credit Card"
            DEBIT_CARD -> "Debit Card"
            MOBILE_PAYMENT -> "Mobile Payment"
            FUEL_CARD -> "Fuel Card"
            OTHER -> "Other"
        }
    }
}