package com.example.database.service

import kotlinx.serialization.Serializable

@Serializable
data class ServiceResponce (
    val id: Long,
    val title: String,
    val category: String,
    val description: String,
    val price: Double,
    val duration: Double,
    val evaluation: Double
)