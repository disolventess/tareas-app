package com.example.lab08

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TaskViewModel(private val taskDao: TaskDao) : ViewModel() {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            _tasks.value = taskDao.getAllTasks()
        }
    }

    fun addTask(description: String) {
        viewModelScope.launch {
            taskDao.insertTask(Task(description = description))
            loadTasks()
        }
    }

    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            taskDao.updateTask(task.copy(isCompleted = !task.isCompleted))
            loadTasks()
        }
    }

    // Nueva función para editar tareas
    fun updateTask(task: Task) {
        viewModelScope.launch {
            taskDao.updateTask(task)
            loadTasks()
        }
    }

    suspend fun deleteAllTasks() {
        taskDao.deleteAllTasks()
        loadTasks()
    }

    // Funciones para manejar recordatorios
    fun setReminder(task: Task, reminderTime: Long) {
        viewModelScope.launch {
            taskDao.updateTask(task.copy(reminderTime = reminderTime))
            loadTasks()
        }
    }

    fun cancelReminder(task: Task) {
        viewModelScope.launch {
            taskDao.updateTask(task.copy(reminderTime = null))
            loadTasks()
        }
    }
}