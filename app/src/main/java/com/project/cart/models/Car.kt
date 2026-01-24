package com.project.cart.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.DriveType
import com.project.cart.enums.FuelType
import com.project.cart.enums.TransmissionType
import java.util.Date
import java.util.UUID

@Entity(tableName = "cars")
@TypeConverters(DateConverter::class)

data class Car (
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val brand: String,
    val model: String,
    val year: Int,
    val engineSize: Double, // in liters (e.g., 2.0, 3.5)
    val transmissionType: TransmissionType,
    val fuelType: FuelType,
    val driveType: DriveType,
    val horsepower: Int,
    val vin: String? = null,
    val currentMileage: Double,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    fun getDisplayName(): String = "$year $brand $model"

    fun updateMileage(newMileage: Double): Car {
        return this.copy(
            currentMileage = newMileage,
            lastUpdated = Date()
        )
    }
}