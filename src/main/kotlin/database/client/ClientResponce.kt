package com.example.database.client

import kotlinx.serialization.Serializable

@Serializable
data class ClientResponce (
    val id: Long,
    val name: String,
    val email: String,
    val password: String,
    val birthday: String,
    val phone: String,
)