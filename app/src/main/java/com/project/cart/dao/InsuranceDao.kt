package com.project.cart.dao
import androidx.room.*
import com.project.cart.models.Insurance
import kotlinx.coroutines.flow.Flow

@Dao
interface InsuranceDao {

    @Query("SELECT * FROM insurance WHERE carId = :carId AND isDeleted = 0 ORDER BY expiryDate DESC")
    fun getInsuranceByCarId(carId: String): Flow<List<Insurance>>

    @Query("SELECT * FROM insurance WHERE carId = :carId AND isActive = 1 AND isDeleted = 0 LIMIT 1")
    fun getActiveInsuranceByCarId(carId: String): Flow<Insurance?>

    @Query("SELECT * FROM insurance WHERE id = :insuranceId AND isDeleted = 0")
    fun getInsuranceById(insuranceId: String): Flow<Insurance?>

    @Query("SELECT * FROM insurance WHERE expiryDate <= :expiryThreshold AND isActive = 1 AND isDeleted = 0")
    fun getExpiringInsurance(expiryThreshold: Long): Flow<List<Insurance>>

    @Query("SELECT * FROM insurance WHERE expiryDate < :currentDate AND isActive = 1 AND isDeleted = 0")
    fun getExpiredInsurance(currentDate: Long): Flow<List<Insurance>>

    @Query("SELECT * FROM insurance WHERE isDeleted = 0 ORDER BY expiryDate DESC")
    fun getAllInsurance(): Flow<List<Insurance>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInsurance(insurance: Insurance): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInsurances(insurances: List<Insurance>)

    @Update
    suspend fun updateInsurance(insurance: Insurance)

    @Query("UPDATE insurance SET isActive = 0, lastUpdated = :timestamp WHERE carId = :carId AND id != :currentInsuranceId")
    suspend fun deactivateOtherInsurance(carId: String, currentInsuranceId: String, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE insurance SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :insuranceId")
    suspend fun softDeleteInsurance(insuranceId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteInsurance(insurance: Insurance)

    @Query("DELETE FROM insurance WHERE id = :insuranceId")
    suspend fun deleteInsuranceById(insuranceId: String)

    @Query("DELETE FROM insurance WHERE carId = :carId")
    suspend fun deleteInsuranceByCarId(carId: String)

    @Query("SELECT SUM(price) FROM insurance WHERE carId = :carId AND isDeleted = 0")
    suspend fun getTotalInsuranceCostByCarId(carId: String): Double?
}