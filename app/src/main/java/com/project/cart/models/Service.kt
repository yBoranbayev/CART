package com.project.cart.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.project.cart.converters.DateConverter
import com.project.cart.enums.ServiceType
import java.util.Date
import java.util.UUID

@Entity(tableName = "service_providers")
@TypeConverters(DateConverter::class)
data class ServiceProvider(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    val name: String,
    val type: ServiceType,
    val address: String? = null,
    val phone: String? = null,
    val email: String? = null,
    val website: String? = null,
    val rating: Float? = null, // 0-5 stars
    val notes: String? = null,
    val isFavorite: Boolean = false,
    val createdDate: Date = Date(),
    val lastUpdated: Date = Date(),
    val isDeleted: Boolean = false
)