package com.project.cart.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.MaintenanceCategory
import com.project.cart.enums.PaymentMethod
import java.util.Date
import java.util.UUID

@Entity(
    tableName = "maintenance_records",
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
data class MaintenanceRecord(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val date: Date,
    val mileage: Double,
    val maintenanceType: MaintenanceCategory,
    val description: String,
    val cost: Double,
    val serviceProvider: String? = null,
    val technicianName: String? = null,
    val partsReplaced: String? = null,
    val laborCost: Double? = null,
    val partsCost: Double? = null,

    // Next service due
    val nextDueDate: Date? = null,
    val nextDueMileage: Double? = null,

    val paymentMethod: PaymentMethod? = null,
    val warrantyInfo: String? = null,
    val receiptId: String? = null,
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Check if next service is due based on date
    fun isNextServiceDueByDate(): Boolean {
        return nextDueDate?.let { Date().after(it) } ?: false
    }

    // Check if next service is due based on mileage
    fun isNextServiceDueByMileage(currentMileage: Double): Boolean {
        return nextDueMileage?.let { currentMileage >= it } ?: false
    }

    // Calculate days until next service
    fun getDaysUntilNextService(): Long? {
        return nextDueDate?.let {
            val currentTime = Date().time
            val nextServiceTime = it.time
            (nextServiceTime - currentTime) / (1000 * 60 * 60 * 24)
        }
    }

    // Calculate miles until next service
    fun getMilesUntilNextService(currentMileage: Double): Double? {
        return nextDueMileage?.let { it - currentMileage }
    }
}