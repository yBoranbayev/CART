package com.project.cart.dao
import androidx.room.*
import com.project.cart.models.Car
import kotlinx.coroutines.flow.Flow

@Dao
interface CarDao {

    @Query("SELECT * FROM cars WHERE isDeleted = 0 ORDER BY createdDate DESC")
    fun getAllCars(): Flow<List<Car>>

    @Query("SELECT * FROM cars WHERE id = :carId AND isDeleted = 0")
    fun getCarById(carId: String): Flow<Car?>

    @Query("SELECT * FROM cars WHERE id = :carId AND isDeleted = 0")
    suspend fun getCarByIdSync(carId: String): Car?

    @Query("SELECT * FROM cars WHERE brand = :brand AND isDeleted = 0")
    fun getCarsByBrand(brand: String): Flow<List<Car>>

    @Query("SELECT * FROM cars WHERE year = :year AND isDeleted = 0")
    fun getCarsByYear(year: Int): Flow<List<Car>>

    @Query("SELECT * FROM cars WHERE fuelType = :fuelType AND isDeleted = 0")
    fun getCarsByFuelType(fuelType: String): Flow<List<Car>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCar(car: Car): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCars(cars: List<Car>)

    @Update
    suspend fun updateCar(car: Car)

    @Query("UPDATE cars SET currentMileage = :mileage, lastUpdated = :timestamp WHERE id = :carId")
    suspend fun updateCarMileage(carId: String, mileage: Double, timestamp: Long)

    @Query("UPDATE cars SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :carId")
    suspend fun softDeleteCar(carId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteCar(car: Car)

    @Query("DELETE FROM cars WHERE id = :carId")
    suspend fun deleteCarById(carId: String)

    @Query("DELETE FROM cars")
    suspend fun deleteAllCars()

    @Query("SELECT COUNT(*) FROM cars WHERE isDeleted = 0")
    fun getCarCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM cars WHERE isDeleted = 0")
    suspend fun getCarCountSync(): Int

    @Query("SELECT DISTINCT brand FROM cars WHERE isDeleted = 0 ORDER BY brand ASC")
    fun getAllBrands(): Flow<List<String>>
}