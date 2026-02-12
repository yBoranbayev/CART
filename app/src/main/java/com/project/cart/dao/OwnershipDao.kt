package com.project.cart.dao
import androidx.room.*
import com.project.cart.models.Ownership
import kotlinx.coroutines.flow.Flow

@Dao
interface OwnershipDao {

    @Query("SELECT * FROM ownership WHERE carId = :carId AND isDeleted = 0 LIMIT 1")
    fun getOwnershipByCarId(carId: String): Flow<Ownership?>

    @Query("SELECT * FROM ownership WHERE carId = :carId AND isDeleted = 0 LIMIT 1")
    suspend fun getOwnershipByCarIdSync(carId: String): Ownership?

    @Query("SELECT * FROM ownership WHERE id = :ownershipId AND isDeleted = 0")
    fun getOwnershipById(ownershipId: String): Flow<Ownership?>

    @Query("SELECT * FROM ownership WHERE registrationExpiryDate <= :expiryThreshold AND isDeleted = 0")
    fun getExpiringRegistrations(expiryThreshold: Long): Flow<List<Ownership>>

    @Query("SELECT * FROM ownership WHERE warrantyExpiryDate <= :currentDate AND isDeleted = 0")
    fun getExpiredWarranties(currentDate: Long): Flow<List<Ownership>>

    @Query("SELECT * FROM ownership WHERE isDeleted = 0 ORDER BY purchaseDate DESC")
    fun getAllOwnerships(): Flow<List<Ownership>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOwnership(ownership: Ownership): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOwnerships(ownerships: List<Ownership>)

    @Update
    suspend fun updateOwnership(ownership: Ownership)

    @Query("UPDATE ownership SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :ownershipId")
    suspend fun softDeleteOwnership(ownershipId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteOwnership(ownership: Ownership)

    @Query("DELETE FROM ownership WHERE id = :ownershipId")
    suspend fun deleteOwnershipById(ownershipId: String)

    @Query("DELETE FROM ownership WHERE carId = :carId")
    suspend fun deleteOwnershipByCarId(carId: String)
}