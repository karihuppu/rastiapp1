package com.example.rastiapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {

    var tasks by mutableStateOf(listOf<Task>())
        private set

    init {
        tasks = listOf(
            Task(1, "Ensimmäinen"),
            Task(2, "Toinen"),
            Task(3, "Kolmas")
        )
    }

    fun toggleDone(id: Int) {
        tasks = tasks.map {
            if (it.id == id) it.copy(done = !it.done) else it
        }
    }

    fun addTask(title: String) {
        val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
        tasks = tasks + Task(nextId, title)
    }
}