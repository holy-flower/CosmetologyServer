package com.example.database.work_schedule

import kotlinx.serialization.Serializable

@Serializable
data class WorkScheduleResponce (
    val employee: Long,
    val timeStart: String,
    val timeEnd: String,
    val monday: Boolean,
    val tuesday: Boolean,
    val wednesday: Boolean,
    val thursday: Boolean,
    val friday: Boolean,
    val saturday: Boolean,
    val sunday: Boolean
)