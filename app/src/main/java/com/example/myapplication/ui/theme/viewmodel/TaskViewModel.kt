package com.example.myapplication.ui.theme.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.ui.theme.repository.TaskRepository
import com.example.myapplication.ui.theme.model.Task

class TaskViewModel : ViewModel() {
    private val repository = TaskRepository()

    var tasks by mutableStateOf(listOf<Task>())
        private set

    var id by mutableStateOf("")
        private set
    var title by mutableStateOf("")
        private set
    var completed by mutableStateOf(false)
        private set

    init {
        refreshTasks() // ← nombre cambiado
    }

    fun onIdChange(newId: String) { this.id = newId }
    fun onTitleChange(newTitle: String) { this.title = newTitle }
    fun onCompletedChange(newCompleted: Boolean) { this.completed = newCompleted }


    private fun refreshTasks() {
        tasks = repository.getTasks()
    }

    fun loadTask(taskId: Int?) {
        if (taskId == null || taskId == -1 || taskId == 0) {
            clearForm()
            return
        }
        val task = repository.getTaskId(taskId)
        task?.let {
            id = it.id.toString()
            title = it.title
            completed = it.completed
        }
    }

    fun addTask(task: Task) {
        repository.addTask(task)
        refreshTasks() // ← nombre cambiado
    }
    fun removeTask(task: Task) {
        repository.removeTask(task)
        refreshTasks() // ← nombre cambiado
    }
    fun toggleTask(task: Task) {
        repository.toggleTask(task)
        refreshTasks() // ← nombre cambiado
    }
    fun getTaskId(id: Int): Task? {
        return repository.getTaskId(id)
    }
    fun clearForm() {
        id = ""
        title = ""
        completed = false
    }
}