package com.project.cart.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.FuelGrade
import com.project.cart.enums.PaymentMethod
import java.util.Date
import java.util.UUID


@Entity(
    tableName = "fuel_records",
    foreignKeys = [
        ForeignKey(
            entity = Car::class,
            parentColumns = ["id"],
            childColumns = ["carId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Receipt::class,
            parentColumns = ["id"],
            childColumns = ["receiptId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index(value = ["carId"]), Index(value = ["receiptId"]), Index(value = ["date"])]
)
@TypeConverters(DateConverter::class)
data class FuelRecord(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val date: Date,
    val mileage: Double,
    val fuelAmount: Double, // in liters or gallons
    val pricePerUnit: Double,
    val totalCost: Double,
    val fuelStation: String? = null,
    val fuelGrade: FuelGrade? = null,
    val isFillUp: Boolean = true, // Full tank or partial
    val paymentMethod: PaymentMethod? = null,
    val receiptId: String? = null,
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Calculate fuel efficiency (MPG or L/100km)
    fun calculateFuelEfficiency(
        previousMileage: Double,
        useMPG: Boolean = true
    ): Double? {
        if (!isFillUp) return null

        val distance = mileage - previousMileage
        if (distance <= 0 || fuelAmount <= 0) return null

        return if (useMPG) {
            // Miles per gallon
            distance / fuelAmount
        } else {
            // Liters per 100km
            (fuelAmount / distance) * 100
        }
    }

    // Calculate cost per mile/km
    fun calculateCostPerDistance(previousMileage: Double): Double? {
        val distance = mileage - previousMileage
        if (distance <= 0) return null
        return totalCost / distance
    }
}
