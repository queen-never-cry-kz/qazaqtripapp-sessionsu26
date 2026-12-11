package com.appai.qazaqtrip

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trips")
data class Trip(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,
    val destination: String,
    val date: String,

    val people: Int,
    val days: Int,

    val transport: Long,
    val hotel: Long,
    val food: Long,
    val extra: Long,

    val totalBudget: Long,

    val completed: Boolean = false
)
