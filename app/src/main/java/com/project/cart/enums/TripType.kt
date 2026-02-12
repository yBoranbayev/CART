package com.project.cart.enums

enum class TripType {
    PERSONAL,
    BUSINESS,
    COMMUTE,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            PERSONAL -> "Personal"
            BUSINESS -> "Business"
            COMMUTE -> "Commute"
            OTHER -> "Other"
        }
    }
}