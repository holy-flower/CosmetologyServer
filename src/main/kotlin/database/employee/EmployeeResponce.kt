package com.example.database.employee

import kotlinx.serialization.Serializable

@Serializable
data class EmployeeResponce (
    val id: Long,
    val name: String,
    val email: String,
    val password: String,
    val phone: String,
    val position: String,
    val experience: String,
    val description: String
)