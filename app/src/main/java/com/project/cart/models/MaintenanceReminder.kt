package com.project.cart.models
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.MaintenanceCategory
import com.project.cart.enums.Priority
import com.project.cart.enums.ReminderType

import java.util.Date
import java.util.UUID

@Entity(
    tableName = "maintenance_reminders",
    foreignKeys = [
        ForeignKey(
            entity = Car::class,
            parentColumns = ["id"],
            childColumns = ["carId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["carId"])]
)
@TypeConverters(DateConverter::class)
data class MaintenanceReminder(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val carId: String,
    val title: String,
    val description: String? = null,
    val reminderType: ReminderType,
    val category: MaintenanceCategory,

    // Date-based reminder
    val dueDate: Date? = null,

    // Mileage-based reminder
    val dueMileage: Double? = null,

    // Status
    val isCompleted: Boolean = false,
    val completedDate: Date? = null,

    // Recurring settings
    val isRecurring: Boolean = false,
    val recurringIntervalDays: Int? = null, // For date-based recurring
    val recurringIntervalMiles: Double? = null, // For mileage-based recurring

    // Priority
    val priority: Priority = Priority.MEDIUM,

    // Notifications
    val notificationEnabled: Boolean = true,
    val notifyDaysBefore: Int? = 7, // For date-based
    val notifyMilesBefore: Double? = 500.0, // For mileage-based

    // Metadata
    val notes: String? = null,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
) {
    // Check if reminder is overdue (for date-based)
    fun isOverdue(): Boolean {
        return when (reminderType) {
            ReminderType.DATE_BASED -> dueDate?.let { Date().after(it) } ?: false
            else -> false
        }
    }

    // Check if mileage is overdue
    fun isMileageOverdue(currentMileage: Double): Boolean {
        return when (reminderType) {
            ReminderType.MILEAGE_BASED, ReminderType.BOTH ->
                dueMileage?.let { currentMileage >= it } ?: false
            else -> false
        }
    }

    // Check if reminder should trigger notification (date-based)
    fun shouldNotifyByDate(): Boolean {
        if (!notificationEnabled || isCompleted) return false

        return dueDate?.let { due ->
            val currentTime = Date().time
            val dueTime = due.time
            val daysUntilDue = (dueTime - currentTime) / (1000 * 60 * 60 * 24)
            val threshold = notifyDaysBefore ?: 7
            daysUntilDue in 0..threshold
        } ?: false
    }

    // Check if reminder should trigger notification (mileage-based)
    fun shouldNotifyByMileage(currentMileage: Double): Boolean {
        if (!notificationEnabled || isCompleted) return false

        return dueMileage?.let { due ->
            val milesUntilDue = due - currentMileage
            val threshold = notifyMilesBefore ?: 500.0
            milesUntilDue in 0.0..threshold
        } ?: false
    }

    // Mark as completed
    fun markCompleted(): MaintenanceReminder {
        return this.copy(
            isCompleted = true,
            completedDate = Date(),
            lastUpdated = Date()
        )
    }

    // Generate next reminder if recurring
    fun generateNextReminder(): MaintenanceReminder? {
        if (!isRecurring) return null

        return when (reminderType) {
            ReminderType.DATE_BASED -> {
                val nextDate = recurringIntervalDays?.let { interval ->
                    Date(dueDate!!.time + interval * 24 * 60 * 60 * 1000L)
                }
                this.copy(
                    id = UUID.randomUUID().toString(),
                    dueDate = nextDate,
                    isCompleted = false,
                    completedDate = null,
                    createdDate = Date(),
                    lastUpdated = Date()
                )
            }
            ReminderType.MILEAGE_BASED -> {
                val nextMileage = recurringIntervalMiles?.let { interval ->
                    dueMileage!! + interval
                }
                this.copy(
                    id = UUID.randomUUID().toString(),
                    dueMileage = nextMileage,
                    isCompleted = false,
                    completedDate = null,
                    createdDate = Date(),
                    lastUpdated = Date()
                )
            }
            ReminderType.BOTH -> {
                val nextDate = recurringIntervalDays?.let { interval ->
                    Date(dueDate!!.time + interval * 24 * 60 * 60 * 1000L)
                }
                val nextMileage = recurringIntervalMiles?.let { interval ->
                    dueMileage!! + interval
                }
                this.copy(
                    id = UUID.randomUUID().toString(),
                    dueDate = nextDate,
                    dueMileage = nextMileage,
                    isCompleted = false,
                    completedDate = null,
                    createdDate = Date(),
                    lastUpdated = Date()
                )
            }
        }
    }
}