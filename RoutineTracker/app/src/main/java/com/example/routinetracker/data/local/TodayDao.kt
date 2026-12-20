package com.example.routinetracker.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) definuje operace čtení a zápisu
 * Dotazy pro čtení vrací Flow<...> -> obrazovka se sama automaticky překreslí jakmile se v databázi něco změní
 * Zápisy (@Insert, @Update, @Delete) mají klíčové slovo suspend, aby běžely na pozadí přes coroutines a nezasekávaly uživatelské rozhraní
 */

@Dao
interface TodayDao {

    // --- Úkoly a denní rutina ---
    @Query("SELECT * FROM daily_tasks WHERE dayOfWeek = :day ORDER BY isDone ASC, id ASC")
    fun observeTasksForDay(day: Int): Flow<List<DailyTaskEntity>>

    @Query("SELECT COUNT(*) FROM daily_tasks")
    suspend fun getTasksCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: DailyTaskEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<DailyTaskEntity>)

    @Update
    suspend fun updateTask(task: DailyTaskEntity)

    @Delete
    suspend fun deleteTask(task: DailyTaskEntity)

    // --- Denní trackery (voda, nálada, energie, doplňky) ---
    @Query("SELECT * FROM daily_metrics WHERE dayOfWeek = :day")
    fun observeMetricForDay(day: Int): Flow<DailyMetricEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMetric(metric: DailyMetricEntity)
}