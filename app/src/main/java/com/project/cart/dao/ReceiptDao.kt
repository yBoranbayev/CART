package com.project.cart.dao

import androidx.room.*
import com.project.cart.models.Receipt
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceiptDao {

    @Query("SELECT * FROM receipts WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC")
    fun getReceiptsByCarId(carId: String): Flow<List<Receipt>>

    @Query("SELECT * FROM receipts WHERE id = :receiptId AND isDeleted = 0")
    fun getReceiptById(receiptId: String): Flow<Receipt?>

    @Query("SELECT * FROM receipts WHERE id = :receiptId AND isDeleted = 0")
    suspend fun getReceiptByIdSync(receiptId: String): Receipt?

    @Query("SELECT * FROM receipts WHERE carId = :carId AND category = :category AND isDeleted = 0 ORDER BY date DESC")
    fun getReceiptsByCategory(carId: String, category: String): Flow<List<Receipt>>

    @Query("SELECT * FROM receipts WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0 ORDER BY date DESC")
    fun getReceiptsByDateRange(carId: String, startDate: Long, endDate: Long): Flow<List<Receipt>>

    @Query("SELECT * FROM receipts WHERE carId = :carId AND vendor = :vendor AND isDeleted = 0 ORDER BY date DESC")
    fun getReceiptsByVendor(carId: String, vendor: String): Flow<List<Receipt>>

    @Query("SELECT * FROM receipts WHERE isOcrProcessed = 0 AND isDeleted = 0")
    fun getUnprocessedReceipts(): Flow<List<Receipt>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReceipt(receipt: Receipt): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReceipts(receipts: List<Receipt>)

    @Update
    suspend fun updateReceipt(receipt: Receipt)

    @Query("UPDATE receipts SET isOcrProcessed = 1, ocrText = :ocrText, lastUpdated = :timestamp WHERE id = :receiptId")
    suspend fun updateOcrData(
        receiptId: String,
        ocrText: String,
        timestamp: Long = System.currentTimeMillis()
    )

    @Query("UPDATE receipts SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :receiptId")
    suspend fun softDeleteReceipt(receiptId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteReceipt(receipt: Receipt)

    @Query("DELETE FROM receipts WHERE id = :receiptId")
    suspend fun deleteReceiptsById(receiptId: String)

    @Query("DELETE FROM receipts WHERE carId = :carId")
    suspend fun deleteReceiptsByCarId(carId: String)

    @Query("SELECT COUNT(*) FROM receipts WHERE carId = :carId AND isDeleted = 0")
    fun getReceiptCount(carId: String): Flow<Int>
}