package com.project.cart.models
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.TripType
import java.util.Date
import java.util.UUID


@Entity(
    tableName = "mileage_records",
    foreignKeys = [
        ForeignKey(
            entity = Car::class,
            parentColumns = ["id"],
            childColumns = ["carId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["carId"]), Index(value = ["date"])]
)
@TypeConverters(DateConverter::class)
data class MileageRecord(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val mileage: Double,
    val date: Date,
    val location: String? = null,
    val tripType: TripType? = null,
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Calculate distance from previous record
    fun calculateDistance(previousMileage: Double): Double {
        return mileage - previousMileage
    }
}