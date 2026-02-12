package com.project.cart.dao

import androidx.room.*
import com.project.cart.models.MileageRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface MileageRecordDao {

    @Query("SELECT * FROM mileage_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC")
    fun getMileageRecordsByCarId(carId: String): Flow<List<MileageRecord>>

    @Query("SELECT * FROM mileage_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC LIMIT 1")
    fun getLatestMileageRecord(carId: String): Flow<MileageRecord?>

    @Query("SELECT * FROM mileage_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC LIMIT 1")
    suspend fun getLatestMileageRecordSync(carId: String): MileageRecord?

    @Query("SELECT * FROM mileage_records WHERE id = :recordId AND isDeleted = 0")
    fun getMileageRecordById(recordId: String): Flow<MileageRecord?>

    @Query("SELECT * FROM mileage_records WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0 ORDER BY date ASC")
    fun getMileageRecordsByDateRange(carId: String, startDate: Long, endDate: Long): Flow<List<MileageRecord>>

    @Query("SELECT * FROM mileage_records WHERE carId = :carId AND tripType = :tripType AND isDeleted = 0 ORDER BY date DESC")
    fun getMileageRecordsByTripType(carId: String, tripType: String): Flow<List<MileageRecord>>

    @Query("SELECT MAX(mileage) FROM mileage_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getHighestMileage(carId: String): Double?

    @Query("SELECT MIN(mileage) FROM mileage_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getLowestMileage(carId: String): Double?

    @Query("SELECT AVG(mileage) FROM mileage_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getAverageMileage(carId: String): Double?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMileageRecord(record: MileageRecord): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMileageRecords(records: List<MileageRecord>)

    @Update
    suspend fun updateMileageRecord(record: MileageRecord)

    @Query("UPDATE mileage_records SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :recordId")
    suspend fun softDeleteMileageRecord(recordId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteMileageRecord(record: MileageRecord)

    @Query("DELETE FROM mileage_records WHERE id = :recordId")
    suspend fun deleteMileageRecordById(recordId: String)

    @Query("DELETE FROM mileage_records WHERE carId = :carId")
    suspend fun deleteMileageRecordsByCarId(carId: String)

    @Query("SELECT COUNT(*) FROM mileage_records WHERE carId = :carId AND isDeleted = 0")
    fun getMileageRecordCount(carId: String): Flow<Int>
}