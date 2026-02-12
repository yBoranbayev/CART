package com.project.cart.enums

enum class CoverageType {
    LIABILITY,
    COLLISION,
    COMPREHENSIVE,
    FULL_COVERAGE,
    THIRD_PARTY,
    THIRD_PARTY_FIRE_THEFT;

    fun getDisplayName(): String {
        return when (this) {
            LIABILITY -> "Liability"
            COLLISION -> "Collision"
            COMPREHENSIVE -> "Comprehensive"
            FULL_COVERAGE -> "Full Coverage"
            THIRD_PARTY -> "Third Party"
            THIRD_PARTY_FIRE_THEFT -> "Third Party Fire & Theft"
        }
    }
}