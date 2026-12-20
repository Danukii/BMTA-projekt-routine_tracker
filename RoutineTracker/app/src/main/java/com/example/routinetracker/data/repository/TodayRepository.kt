package com.example.routinetracker.data.repository

import com.example.routinetracker.data.local.DailyMetricEntity
import com.example.routinetracker.data.local.DailyTaskEntity
import com.example.routinetracker.data.local.TodayDao
import kotlinx.coroutines.flow.Flow

/**
 * Repository = most mezi databází (DAO) a ViewModelem
 */

class TodayRepository(private val todayDao: TodayDao) {

    fun observeTasksForDay(day: Int): Flow<List<DailyTaskEntity>> =
        todayDao.observeTasksForDay(day)

    fun observeMetricForDay(day: Int): Flow<DailyMetricEntity?> =
        todayDao.observeMetricForDay(day)

    suspend fun addTask(day: Int, title: String, timeLabel: String) {
        if (title.isBlank()) return
        todayDao.insertTask(
            DailyTaskEntity(
                dayOfWeek = day,
                title = title.trim(),
                timeLabel = timeLabel.ifBlank { "Anytime" },
                isDone = false
            )
        )
    }

    suspend fun toggleTask(task: DailyTaskEntity) {
        todayDao.updateTask(task.copy(isDone = !task.isDone))
    }

    suspend fun deleteTask(task: DailyTaskEntity) {
        todayDao.deleteTask(task)
    }

    suspend fun saveMetric(metric: DailyMetricEntity) {
        todayDao.upsertMetric(metric)
    }

    //při úplně prvním spuštění aplikace vloží do databáze pár ukázkových položek
    suspend fun seedInitialDataIfEmpty() {
        if (todayDao.getTasksCount() == 0) {
            val sampleTasks = listOf(
                DailyTaskEntity(dayOfWeek = 0, title = "Sklenice vody & citrón", timeLabel = "07:30", isDone = true),
                DailyTaskEntity(dayOfWeek = 0, title = "Ranní skincare rutina", timeLabel = "07:45", isDone = true),
                DailyTaskEntity(dayOfWeek = 0, title = "Příprava na přednášku BMTA", timeLabel = "09:00", isDone = false),
                DailyTaskEntity(dayOfWeek = 0, title = "30 min procházka / strečink", timeLabel = "17:30", isDone = false),
                DailyTaskEntity(dayOfWeek = 0, title = "Čtení před spaním (15 stran)", timeLabel = "21:30", isDone = false)
            )
            todayDao.insertTasks(sampleTasks)
            todayDao.upsertMetric(
                DailyMetricEntity(
                    dayOfWeek = 0,
                    waterGlasses = 5,
                    supplementsDone = true,
                    mood = "Great",
                    energyLevel = 4
                )
            )
        }
    }
}