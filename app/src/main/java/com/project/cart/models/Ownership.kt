package com.project.cart.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import java.util.Date
import java.util.UUID

@Entity(
    tableName = "ownership",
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
data class Ownership(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val licensePlate: String,
    val purchaseDate: Date,
    val purchasePrice: Double,
    val previousOwner: String? = null,
    val numberOfPreviousOwners: Int? = null,
    val purchaseLocation: String? = null,
    val dealerName: String? = null,
    val warrantyExpiryDate: Date? = null,
    val warrantyDetails: String? = null,
    val registrationNumber: String? = null,
    val registrationExpiryDate: Date? = null,
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Calculate ownership duration in years
    fun getOwnershipDurationYears(): Double {
        val currentTime = Date().time
        val purchaseTime = purchaseDate.time
        val millisInYear = 365.25 * 24 * 60 * 60 * 1000
        return (currentTime - purchaseTime) / millisInYear
    }

    // Check if warranty is still valid
    fun isWarrantyValid(): Boolean {
        return warrantyExpiryDate?.let { Date().before(it) } ?: false
    }

    // Check if registration is expired
    fun isRegistrationExpired(): Boolean {
        return registrationExpiryDate?.let { Date().after(it) } ?: false
    }

    // Check if registration is expiring soon
    fun isRegistrationExpiringSoon(daysThreshold: Int = 30): Boolean {
        return registrationExpiryDate?.let {
            val currentTime = Date().time
            val expiryTime = it.time
            val daysUntilExpiry = (expiryTime - currentTime) / (1000 * 60 * 60 * 24)
            daysUntilExpiry in 0..daysThreshold
        } ?: false
    }
}