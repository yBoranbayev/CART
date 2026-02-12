package com.project.cart.models
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.ExpenseCategory
import com.project.cart.enums.PaymentMethod

import java.util.Date
import java.util.UUID

@Entity(
    tableName = "expenses",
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
data class Expense(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val date: Date,
    val category: ExpenseCategory,
    val amount: Double,
    val description: String,
    val mileage: Double? = null,
    val vendor: String? = null,
    val paymentMethod: PaymentMethod? = null,
    val isRecurring: Boolean = false,
    val receiptId: String? = null,
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Calculate cost per mile if mileage is available
    fun getCostPerMile(totalMileage: Double): Double? {
        return mileage?.let { amount / totalMileage }
    }
}
