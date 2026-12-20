package com.example.routinetracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_metrics")
data class DailyMetricEntity(
    @PrimaryKey val dayOfWeek: Int, // 0..6 (jeden záznam pro každý den v týdnu)
    val waterGlasses: Int = 0,      // cíl je 8 sklenic
    val supplementsDone: Boolean = false,
    val mood: String = "Good",      // Great, Good, Okay, Low
    val energyLevel: Int = 3        // 1..5
)