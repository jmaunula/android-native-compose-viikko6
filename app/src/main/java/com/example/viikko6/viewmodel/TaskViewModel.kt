package com.example.viikko6.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.viikko6.data.model.TaskEntity
import com.example.viikko6.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    val tasks: StateFlow<List<TaskEntity>> = repository.allTasks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    private val _selectedTask = MutableStateFlow<TaskEntity?>(null)
    val selectedTask: StateFlow<TaskEntity?> = _selectedTask

    val addTaskDialogVisible = MutableStateFlow(false)


    fun openTask(id: Int) {
        val task = tasks.value.find { it.id == id }
        _selectedTask.value = task
    }

    fun closeDialog() {
        _selectedTask.value = null
    }

    fun addTask(task: TaskEntity) = viewModelScope.launch {
        repository.insert(task)
        addTaskDialogVisible.value = false
    }

    fun updateTask(task: TaskEntity) = viewModelScope.launch {
        repository.update(task)
        closeDialog()
    }

    fun removeTask(task: TaskEntity) = viewModelScope.launch {
        repository.delete(task)
        closeDialog()
    }

    fun toggleDone(task: TaskEntity) = viewModelScope.launch {
        val updatedTask = task.copy(done = !task.done)
        repository.update(updatedTask)
    }
}