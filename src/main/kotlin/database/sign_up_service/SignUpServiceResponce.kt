package com.example.database.sign_up_service

import kotlinx.serialization.Serializable

@Serializable
data class SignUpServiceResponce (
    val id: Long,
    val client: Long,
    val employee: Long,
    val service: Long,
    val additional: String,
    val status: String
)