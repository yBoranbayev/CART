package com.project.cart.dao
import androidx.room.*
import com.project.cart.models.ServiceProvider
import kotlinx.coroutines.flow.Flow

@Dao
interface ServiceProviderDao {

    @Query("SELECT * FROM service_providers WHERE isDeleted = 0 ORDER BY name ASC")
    fun getAllServiceProviders(): Flow<List<ServiceProvider>>

    @Query("SELECT * FROM service_providers WHERE id = :providerId AND isDeleted = 0")
    fun getServiceProviderById(providerId: String): Flow<ServiceProvider?>

    @Query("SELECT * FROM service_providers WHERE type = :type AND isDeleted = 0 ORDER BY name ASC")
    fun getServiceProvidersByType(type: String): Flow<List<ServiceProvider>>

    @Query("SELECT * FROM service_providers WHERE isFavorite = 1 AND isDeleted = 0 ORDER BY name ASC")
    fun getFavoriteServiceProviders(): Flow<List<ServiceProvider>>

    @Query("SELECT * FROM service_providers WHERE name LIKE '%' || :query || '%' AND isDeleted = 0 ORDER BY name ASC")
    fun searchServiceProviders(query: String): Flow<List<ServiceProvider>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServiceProvider(provider: ServiceProvider): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServiceProviders(providers: List<ServiceProvider>)

    @Update
    suspend fun updateServiceProvider(provider: ServiceProvider)

    @Query("UPDATE service_providers SET isFavorite = :isFavorite, lastUpdated = :timestamp WHERE id = :providerId")
    suspend fun updateFavoriteStatus(providerId: String, isFavorite: Boolean, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE service_providers SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :providerId")
    suspend fun softDeleteServiceProvider(providerId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteServiceProvider(provider: ServiceProvider)

    @Query("DELETE FROM service_providers WHERE id = :providerId")
    suspend fun deleteServiceProviderById(providerId: String)

    @Query("SELECT COUNT(*) FROM service_providers WHERE isDeleted = 0")
    fun getServiceProviderCount(): Flow<Int>
}