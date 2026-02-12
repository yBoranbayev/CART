package com.project.cart.dao


import androidx.room.*
import com.project.cart.models.FuelRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface FuelRecordDao {

    @Query("SELECT * FROM fuel_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC")
    fun getFuelRecordsByCarId(carId: String): Flow<List<FuelRecord>>

    @Query("SELECT * FROM fuel_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC LIMIT 1")
    fun getLatestFuelRecord(carId: String): Flow<FuelRecord?>

    @Query("SELECT * FROM fuel_records WHERE carId = :carId AND isDeleted = 0 ORDER BY date DESC LIMIT 1")
    suspend fun getLatestFuelRecordSync(carId: String): FuelRecord?

    @Query("SELECT * FROM fuel_records WHERE id = :recordId AND isDeleted = 0")
    fun getFuelRecordById(recordId: String): Flow<FuelRecord?>

    @Query("SELECT * FROM fuel_records WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0 ORDER BY date DESC")
    fun getFuelRecordsByDateRange(carId: String, startDate: Long, endDate: Long): Flow<List<FuelRecord>>

    @Query("SELECT * FROM fuel_records WHERE carId = :carId AND isFillUp = 1 AND isDeleted = 0 ORDER BY date DESC")
    fun getFullTankRecords(carId: String): Flow<List<FuelRecord>>

    @Query("SELECT * FROM fuel_records WHERE carId = :carId AND fuelStation = :station AND isDeleted = 0 ORDER BY date DESC")
    fun getFuelRecordsByStation(carId: String, station: String): Flow<List<FuelRecord>>

    @Query("SELECT SUM(totalCost) FROM fuel_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getTotalFuelCost(carId: String): Double?

    @Query("SELECT SUM(totalCost) FROM fuel_records WHERE carId = :carId AND date BETWEEN :startDate AND :endDate AND isDeleted = 0")
    suspend fun getTotalFuelCostByDateRange(carId: String, startDate: Long, endDate: Long): Double?

    @Query("SELECT SUM(fuelAmount) FROM fuel_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getTotalFuelAmount(carId: String): Double?

    @Query("SELECT AVG(pricePerUnit) FROM fuel_records WHERE carId = :carId AND isDeleted = 0")
    suspend fun getAverageFuelPrice(carId: String): Double?

    @Query("SELECT DISTINCT fuelStation FROM fuel_records WHERE carId = :carId AND fuelStation IS NOT NULL AND isDeleted = 0 ORDER BY fuelStation ASC")
    fun getAllFuelStations(carId: String): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFuelRecord(record: FuelRecord): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFuelRecords(records: List<FuelRecord>)

    @Update
    suspend fun updateFuelRecord(record: FuelRecord)

    @Query("UPDATE fuel_records SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :recordId")
    suspend fun softDeleteFuelRecord(recordId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteFuelRecord(record: FuelRecord)

    @Query("DELETE FROM fuel_records WHERE id = :recordId")
    suspend fun deleteFuelRecordById(recordId: String)

    @Query("DELETE FROM fuel_records WHERE carId = :carId")
    suspend fun deleteFuelRecordsByCarId(carId: String)

    @Query("SELECT COUNT(*) FROM fuel_records WHERE carId = :carId AND isDeleted = 0")
    fun getFuelRecordCount(carId: String): Flow<Int>
}