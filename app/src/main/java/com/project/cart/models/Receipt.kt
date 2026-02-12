package com.project.cart.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.ReceiptCategory
import java.util.Date
import java.util.UUID

@Entity(
    tableName = "receipts",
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
data class Receipt(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val imagePath: String, // Local file path or URI
    val imageUrl: String? = null, // Cloud storage URL if applicable
    val date: Date,
    val vendor: String? = null,
    val amount: Double? = null,
    val category: ReceiptCategory? = null,
    val notes: String? = null,

    // OCR extracted data (if implemented)
    val ocrText: String? = null,
    val isOcrProcessed: Boolean = false,

    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Get file extension from path
    fun getFileExtension(): String {
        return imagePath.substringAfterLast('.', "")
    }

    // Check if image exists
    fun hasValidImage(): Boolean {
        return imagePath.isNotEmpty()
    }
}