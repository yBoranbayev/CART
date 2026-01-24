package com.project.cart.enums

enum class MaintenanceCategory {
    OIL_CHANGE,
    TIRE_ROTATION,
    BRAKE_SERVICE,
    BATTERY_CHECK,
    AIR_FILTER,
    TRANSMISSION_SERVICE,
    COOLANT_FLUSH,
    SPARK_PLUGS,
    TIMING_BELT,
    INSPECTION,
    WHEEL_ALIGNMENT,
    TIRE_REPLACEMENT,
    WIPER_BLADES,
    EMISSION_TEST,
    OTHER;

    fun getDisplayName(): String {
        return when (this) {
            OIL_CHANGE -> "Oil Change"
            TIRE_ROTATION -> "Tire Rotation"
            BRAKE_SERVICE -> "Brake Service"
            BATTERY_CHECK -> "Battery Check"
            AIR_FILTER -> "Air Filter"
            TRANSMISSION_SERVICE -> "Transmission Service"
            COOLANT_FLUSH -> "Coolant Flush"
            SPARK_PLUGS -> "Spark Plugs"
            TIMING_BELT -> "Timing Belt"
            INSPECTION -> "Inspection"
            WHEEL_ALIGNMENT -> "Wheel Alignment"
            TIRE_REPLACEMENT -> "Tire Replacement"
            WIPER_BLADES -> "Wiper Blades"
            EMISSION_TEST -> "Emission Test"
            OTHER -> "Other"
        }
    }
}