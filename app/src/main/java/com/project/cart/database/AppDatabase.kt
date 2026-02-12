package com.project.cart.database
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.converters.EnumConverters
import com.project.cart.dao.CarDao
import com.project.cart.dao.ExpenseDao
import com.project.cart.dao.FuelRecordDao
import com.project.cart.dao.InsuranceDao
import com.project.cart.dao.MaintenanceRecordDao
import com.project.cart.dao.MaintenanceReminderDao
import com.project.cart.dao.MileageRecordDao
import com.project.cart.dao.OwnershipDao
import com.project.cart.dao.ReceiptDao
import com.project.cart.dao.ServiceProviderDao
import com.project.cart.models.Car
import com.project.cart.models.Expense
import com.project.cart.models.FuelRecord
import com.project.cart.models.Insurance
import com.project.cart.models.MaintenanceRecord
import com.project.cart.models.MaintenanceReminder
import com.project.cart.models.MileageRecord
import com.project.cart.models.Ownership
import com.project.cart.models.Receipt
import com.project.cart.models.ServiceProvider


@Database(
    entities = [
        Car::class,
        Insurance::class,
        Ownership::class,
        MaintenanceReminder::class,
        MileageRecord::class,
        FuelRecord::class,
        Expense::class,
        MaintenanceRecord::class,
        Receipt::class,
        ServiceProvider::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(DateConverter::class, EnumConverters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun carDao(): CarDao
    abstract fun insuranceDao(): InsuranceDao
    abstract fun ownershipDao(): OwnershipDao
    abstract fun maintenanceReminderDao(): MaintenanceReminderDao
    abstract fun mileageRecordDao(): MileageRecordDao
    abstract fun fuelRecordDao(): FuelRecordDao
    abstract fun expenseDao(): ExpenseDao
    abstract fun maintenanceRecordDao(): MaintenanceRecordDao
    abstract fun receiptDao(): ReceiptDao
    abstract fun serviceProviderDao(): ServiceProviderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "car_maintenance_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}