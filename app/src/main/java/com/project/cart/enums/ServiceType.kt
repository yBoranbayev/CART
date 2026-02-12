package com.project.cart.enums

enum class ServiceType {
    MECHANIC,
    DEALERSHIP,
    OIL_CHANGE,
    TIRE_SHOP,
    BODY_SHOP,
    CAR_WASH,
    DETAILING,
    INSURANCE_PROVIDER,
    GAS_STATION,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            MECHANIC -> "Mechanic"
            DEALERSHIP -> "Dealership"
            OIL_CHANGE -> "Oil Change"
            TIRE_SHOP -> "Tire Shop"
            BODY_SHOP -> "Body Shop"
            CAR_WASH -> "Car Wash"
            DETAILING -> "Detailing"
            INSURANCE_PROVIDER -> "Insurance Provider"
            GAS_STATION -> "Gas Station"
            OTHER -> "Other"
        }
    }
}