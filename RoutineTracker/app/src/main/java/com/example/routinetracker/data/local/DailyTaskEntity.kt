package com.example.routinetracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_tasks")
data class DailyTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dayOfWeek: Int,       // 0 = Mon, 1 = Tue, ..., 6 = Sun
    val title: String,
    val timeLabel: String,    // např. "07:30" nebo "Morning"
    val isDone: Boolean = false
)