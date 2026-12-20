package com.example.routinetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.routinetracker.data.local.DailyMetricEntity
import com.example.routinetracker.data.local.DailyTaskEntity
import com.example.routinetracker.data.repository.TodayRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel drží stav obrazovky v objektu TodayUiState přes StateFlow
 * Když se telefon otočí na šířku, ViewModel v paměti přežije, takže uživatel neztratí rozdělaný stav
 * + počítá celkové procento splnění dne
 */

data class TodayUiState(
    val selectedDay: Int = 0,
    val tasks: List<DailyTaskEntity> = emptyList(),
    val metric: DailyMetricEntity = DailyMetricEntity(dayOfWeek = 0),
    val completionPercent: Int = 0
)

class TodayViewModel(private val repository: TodayRepository) : ViewModel() {

    private val _selectedDay = MutableStateFlow(0) // 0 = Mon .. 6 = Sun

    init {
        viewModelScope.launch {
            repository.seedInitialDataIfEmpty()
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val uiState: StateFlow<TodayUiState> = _selectedDay.flatMapLatest { day ->
        combine(
            repository.observeTasksForDay(day),
            repository.observeMetricForDay(day)
        ) { tasks, metric ->
            val currentMetric = metric ?: DailyMetricEntity(dayOfWeek = day)
            val totalPoints = tasks.size + 2 // úkoly + pitný režim (aspoň 6 sklenic) + suplementy
            val doneTasks = tasks.count { it.isDone }
            val waterPoint = if (currentMetric.waterGlasses >= 6) 1 else 0
            val suppPoint = if (currentMetric.supplementsDone) 1 else 0
            val percent = if (totalPoints > 0) {
                (((doneTasks + waterPoint + suppPoint).toFloat() / totalPoints) * 100).toInt()
            } else 0

            TodayUiState(
                selectedDay = day,
                tasks = tasks,
                metric = currentMetric,
                completionPercent = percent.coerceIn(0, 100)
            )
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TodayUiState()
    )

    fun selectDay(dayIndex: Int) {
        _selectedDay.value = dayIndex.coerceIn(0, 6)
    }

    fun addTask(title: String, timeLabel: String) {
        viewModelScope.launch {
            repository.addTask(_selectedDay.value, title, timeLabel)
        }
    }

    fun toggleTask(task: DailyTaskEntity) {
        viewModelScope.launch {
            repository.toggleTask(task)
        }
    }

    fun deleteTask(task: DailyTaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    fun changeWater(delta: Int) {
        val current = uiState.value.metric
        val updated = current.copy(waterGlasses = (current.waterGlasses + delta).coerceIn(0, 8))
        viewModelScope.launch { repository.saveMetric(updated) }
    }

    fun toggleSupplements() {
        val current = uiState.value.metric
        val updated = current.copy(supplementsDone = !current.supplementsDone)
        viewModelScope.launch { repository.saveMetric(updated) }
    }

    fun setMood(mood: String) {
        val current = uiState.value.metric
        val updated = current.copy(mood = mood)
        viewModelScope.launch { repository.saveMetric(updated) }
    }

    fun setEnergy(level: Int) {
        val current = uiState.value.metric
        val updated = current.copy(energyLevel = level.coerceIn(1, 5))
        viewModelScope.launch { repository.saveMetric(updated) }
    }
}

class TodayViewModelFactory(private val repository: TodayRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodayViewModel::class.java)) {
            return TodayViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}