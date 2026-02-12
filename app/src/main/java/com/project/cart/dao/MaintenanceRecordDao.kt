package com.project.cart.dao

import androidx.room.*
import com.project.cart.models.MaintenanceRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface MaintenanceRecordDao {

    @Query("SELECT * FROM maintenance_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC")
    fun getMaintenanceRecordsByCarId(carId: String): Flow<List<MaintenanceRecord>>

    @Query("SELECT * FROM maintenance_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC LIMIT 1")
    fun getLatestMaintenanceRecord(carId: String): Flow<MaintenanceRecord?>

    @Query("SELECT * FROM maintenance_records WHERE id = :recordId AND isDeleted = 0")
    fun getMaintenanceRecordById(recordId: String): Flow<MaintenanceRecord?>

    @Query("SELECT * FROM maintenance_records WHERE carId = :carId AND maintenanceType = :type AND isDeleted = 0 ORDER BY date DESC")
    fun getMaintenanceRecordsByType(carId: String, type: String): Flow<List<MaintenanceRecord>>

    @Query("SELECT * FROM maintenance_records WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0 ORDER BY date DESC")
    fun getMaintenanceRecordsByDateRange(carId: String, startDate: Long, endDate: Long): Flow<List<MaintenanceRecord>>

    @Query("SELECT * FROM maintenance_records WHERE carId = :carId AND serviceProvider = :provider AND isDeleted = 0 ORDER BY date DESC")
    fun getMaintenanceRecordsByProvider(carId: String, provider: String): Flow<List<MaintenanceRecord>>

    @Query("SELECT * FROM maintenance_records WHERE nextDueDate <= :dueThreshold AND isDeleted = 0")
    fun getUpcomingMaintenanceByDate(dueThreshold: Long): Flow<List<MaintenanceRecord>>

    @Query("SELECT * FROM maintenance_records WHERE carId = :carId AND nextDueMileage <= :currentMileage AND isDeleted = 0")
    fun getOverdueMaintenanceByMileage(carId: String, currentMileage: Double): Flow<List<MaintenanceRecord>>

    @Query("SELECT SUM(cost) FROM maintenance_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getTotalMaintenanceCost(carId: String): Double?

    @Query("SELECT SUM(cost) FROM maintenance_records WHERE carId = :carId AND maintenanceType = :type AND isDeleted = 0")
    suspend fun getTotalMaintenanceCostByType(carId: String, type: String): Double?

    @Query("SELECT SUM(cost) FROM maintenance_records WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0")
    suspend fun getTotalMaintenanceCostByDateRange(carId: String, startDate: Long, endDate: Long): Double?

    @Query("SELECT AVG(cost) FROM maintenance_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getAverageMaintenanceCost(carId: String): Double?

    @Query("SELECT DISTINCT serviceProvider FROM maintenance_records WHERE carId = :carId AND serviceProvider IS NOT NULL AND isDeleted = 0 ORDER BY serviceProvider ASC")
    fun getAllServiceProviders(carId: String): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaintenanceRecord(record: MaintenanceRecord): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaintenanceRecords(records: List<MaintenanceRecord>)

    @Update
    suspend fun updateMaintenanceRecord(record: MaintenanceRecord)

    @Query("UPDATE maintenance_records SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :recordId")
    suspend fun softDeleteMaintenanceRecord(recordId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteMaintenanceRecord(record: MaintenanceRecord)

    @Query("DELETE FROM maintenance_records WHERE id = :recordId")
    suspend fun deleteMaintenanceRecordById(recordId: String)

    @Query("DELETE FROM maintenance_records WHERE carId = :carId")
    suspend fun deleteMaintenanceRecordsByCarId(carId: String)

    @Query("SELECT COUNT(*) FROM maintenance_records WHERE carId = :carId AND isDeleted = 0")
    fun getMaintenanceRecordCount(carId: String): Flow<Int>
}