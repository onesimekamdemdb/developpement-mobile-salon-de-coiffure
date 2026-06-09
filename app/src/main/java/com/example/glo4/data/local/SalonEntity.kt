package com.example.glo4.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "salons")
data class SalonEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val address: String,
    val rating: Double,
    val imageUrl: String
)