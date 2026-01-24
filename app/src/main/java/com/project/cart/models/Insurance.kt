package com.project.cart.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.CoverageType

import java.util.Date
import java.util.UUID

@Entity(
    tableName = "insurance",
    foreignKeys = [
        ForeignKey(
            entity = Car::class,
            parentColumns = ["id"],
            childColumns = ["carId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["carId"])]
)
@TypeConverters(DateConverter::class)
data class Insurance(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val provider: String,
    val policyNumber: String? = null,
    val expiryDate: Date,
    val price: Double,
    val coverageType: CoverageType,
    val startDate: Date,
    val isActive: Boolean = true,
    val deductible: Double? = null,
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Check if insurance is expired
    fun isExpired(): Boolean {
        return Date().after(expiryDate)
    }

    // Check if insurance is expiring soon (within 30 days)
    fun isExpiringSoon(daysThreshold: Int = 30): Boolean {
        val currentTime = Date().time
        val expiryTime = expiryDate.time
        val daysUntilExpiry = (expiryTime - currentTime) / (1000 * 60 * 60 * 24)
        return daysUntilExpiry in 0..daysThreshold
    }

    // Get days until expiry
    fun getDaysUntilExpiry(): Long {
        val currentTime = Date().time
        val expiryTime = expiryDate.time
        return (expiryTime - currentTime) / (1000 * 60 * 60 * 24)
    }
}