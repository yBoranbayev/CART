package com.project.cart.converters

import androidx.room.TypeConverter
import com.project.cart.enums.CoverageType
import com.project.cart.enums.DriveType
import com.project.cart.enums.FuelType
import com.project.cart.enums.MaintenanceCategory
import com.project.cart.enums.Priority
import com.project.cart.enums.ReminderType
import com.project.cart.enums.TransmissionType

class EnumConverters {
    @TypeConverter
    fun fromTransmissionType(value: TransmissionType): String {
        return value.name
    }

    @TypeConverter
    fun toTransmissionType(value: String): TransmissionType {
        return TransmissionType.valueOf(value)
    }

    @TypeConverter
    fun fromFuelType(value: FuelType): String {
        return value.name
    }

    @TypeConverter
    fun toFuelType(value: String): FuelType {
        return FuelType.valueOf(value)
    }

    @TypeConverter
    fun fromDriveType(value: DriveType): String {
        return value.name
    }

    @TypeConverter
    fun toDriveType(value: String): DriveType {
        return DriveType.valueOf(value)
    }

    @TypeConverter
    fun fromCoverageType(value: CoverageType): String = value.name

    @TypeConverter
    fun toCoverageType(value: String): CoverageType = CoverageType.valueOf(value)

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
}