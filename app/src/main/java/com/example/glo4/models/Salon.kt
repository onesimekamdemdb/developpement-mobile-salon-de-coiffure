package com.example.glo4.models

data class Salon(
    val name: String,
    val address: String,
    val rating: Double,
    val reviewCount: Int,
    val imageUrl: String,
    val category: String
)