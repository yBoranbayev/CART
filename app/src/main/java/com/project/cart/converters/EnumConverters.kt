package com.project.cart.converters

import androidx.room.TypeConverter
import com.project.cart.enums.CoverageType
import com.project.cart.enums.DriveType
import com.project.cart.enums.ExpenseCategory
import com.project.cart.enums.FuelGrade
import com.project.cart.enums.FuelType
import com.project.cart.enums.MaintenanceCategory
import com.project.cart.enums.PaymentMethod
import com.project.cart.enums.Priority
import com.project.cart.enums.ReceiptCategory
import com.project.cart.enums.ReminderType
import com.project.cart.enums.ServiceType
import com.project.cart.enums.TransmissionType
import com.project.cart.enums.TripType

class EnumConverters {
    // Car enums
    @TypeConverter
    fun fromTransmissionType(value: TransmissionType): String = value.name

    @TypeConverter
    fun toTransmissionType(value: String): TransmissionType = TransmissionType.valueOf(value)

    @TypeConverter
    fun fromFuelType(value: FuelType): String = value.name

    @TypeConverter
    fun toFuelType(value: String): FuelType = FuelType.valueOf(value)

    @TypeConverter
    fun fromDriveType(value: DriveType): String = value.name

    @TypeConverter
    fun toDriveType(value: String): DriveType = DriveType.valueOf(value)

    // Insurance enums
    @TypeConverter
    fun fromCoverageType(value: CoverageType): String = value.name

    @TypeConverter
    fun toCoverageType(value: String): CoverageType = CoverageType.valueOf(value)

    // Reminder enums
    @TypeConverter
    fun fromReminderType(value: ReminderType): String = value.name

    @TypeConverter
    fun toReminderType(value: String): ReminderType = ReminderType.valueOf(value)

    @TypeConverter
    fun fromMaintenanceCategory(value: MaintenanceCategory): String = value.name

    @TypeConverter
    fun toMaintenanceCategory(value: String): MaintenanceCategory = MaintenanceCategory.valueOf(value)

    @TypeConverter
    fun fromPriority(value: Priority): String = value.name

    @TypeConverter
    fun toPriority(value: String): Priority = Priority.valueOf(value)

    // Mileage enums
    @TypeConverter
    fun fromTripType(value: TripType): String = value.name

    @TypeConverter
    fun toTripType(value: String): TripType = TripType.valueOf(value)

    // Fuel enums
    @TypeConverter
    fun fromFuelGrade(value: FuelGrade): String = value.name

    @TypeConverter
    fun toFuelGrade(value: String): FuelGrade = FuelGrade.valueOf(value)

    @TypeConverter
    fun fromPaymentMethod(value: PaymentMethod): String = value.name

    @TypeConverter
    fun toPaymentMethod(value: String): PaymentMethod = PaymentMethod.valueOf(value)

    // Expense enums
    @TypeConverter
    fun fromExpenseCategory(value: ExpenseCategory): String = value.name

    @TypeConverter
    fun toExpenseCategory(value: String): ExpenseCategory = ExpenseCategory.valueOf(value)

    // Receipt enums
    @TypeConverter
    fun fromReceiptCategory(value: ReceiptCategory): String = value.name

    @TypeConverter
    fun toReceiptCategory(value: String): ReceiptCategory = ReceiptCategory.valueOf(value)

    // Service Provider enums
    @TypeConverter
    fun fromServiceType(value: ServiceType): String = value.name

    @TypeConverter
    fun toServiceType(value: String): ServiceType = ServiceType.valueOf(value)
}