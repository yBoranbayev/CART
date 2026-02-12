package com.project.cart.dao

import androidx.room.*
import com.project.cart.models.MaintenanceReminder
import kotlinx.coroutines.flow.Flow

@Dao
interface MaintenanceReminderDao {

    @Query("SELECT * FROM maintenance_reminders WHERE carId = :carId AND isDeleted = 0 ORDER BY CASE WHEN dueDate IS NOT NULL THEN dueDate ELSE 9999999999999 END ASC")
    fun getRemindersByCarId(carId: String): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE carId = :carId AND isCompleted = 0 AND isDeleted = 0 ORDER BY priority DESC, dueDate ASC")
    fun getActiveRemindersByCarId(carId: String): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE carId = :carId AND isCompleted = 1 AND isDeleted = 0 ORDER BY completedDate DESC")
    fun getCompletedRemindersByCarId(carId: String): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE id = :reminderId AND isDeleted = 0")
    fun getReminderById(reminderId: String): Flow<MaintenanceReminder?>

    @Query("SELECT * FROM maintenance_reminders WHERE isCompleted = 0 AND isDeleted = 0 ORDER BY priority DESC, dueDate ASC")
    fun getAllActiveReminders(): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE dueDate <= :dueThreshold AND isCompleted = 0 AND isDeleted = 0")
    fun getUpcomingRemindersByDate(dueThreshold: Long): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE dueMileage <= :currentMileage AND isCompleted = 0 AND isDeleted = 0")
    fun getOverdueMileageReminders(currentMileage: Double): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE dueDate < :currentDate AND isCompleted = 0 AND isDeleted = 0")
    fun getOverdueReminders(currentDate: Long): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE category = :category AND carId = :carId AND isDeleted = 0")
    fun getRemindersByCategory(carId: String, category: String): Flow<List<MaintenanceReminder>>

    @Query("SELECT * FROM maintenance_reminders WHERE priority = :priority AND isCompleted = 0 AND isDeleted = 0")
    fun getRemindersByPriority(priority: String): Flow<List<MaintenanceReminder>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: MaintenanceReminder): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminders(reminders: List<MaintenanceReminder>)

    @Update
    suspend fun updateReminder(reminder: MaintenanceReminder)

    @Query("UPDATE maintenance_reminders SET isCompleted = 1, completedDate = :completedDate, lastUpdated = :timestamp WHERE id = :reminderId")
    suspend fun markReminderCompleted(reminderId: String, completedDate: Long, timestamp: Long = System.currentTimeMillis())

    @Query("UPDATE maintenance_reminders SET isDeleted = 1, lastUpdated = :timestamp WHERE id = :reminderId")
    suspend fun softDeleteReminder(reminderId: String, timestamp: Long = System.currentTimeMillis())

    @Delete
    suspend fun deleteReminder(reminder: MaintenanceReminder)

    @Query("DELETE FROM maintenance_reminders WHERE id = :reminderId")
    suspend fun deleteReminderById(reminderId: String)

    @Query("DELETE FROM maintenance_reminders WHERE carId = :carId")
    suspend fun deleteRemindersByCarId(carId: String)

    @Query("SELECT COUNT(*) FROM maintenance_reminders WHERE carId = :carId AND isCompleted = 0 AND isDeleted = 0")
    fun getActiveReminderCount(carId: String): Flow<Int>
}