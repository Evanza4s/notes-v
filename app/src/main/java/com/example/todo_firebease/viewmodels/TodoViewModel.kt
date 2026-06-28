package com.example.todo_firebease.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo_firebease.models.DataModel
import com.example.todo_firebease.notifications.AndroidAlarmScheduler
import com.example.todo_firebease.repositories.TodoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TodoRepository()
    private val alarmScheduler = AndroidAlarmScheduler(application)

    private val _todos = MutableStateFlow<List<DataModel>>(emptyList())
    val todos: StateFlow<List<DataModel>> = _todos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun loadTodos() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getTodos()
                .catch { e ->
                    _errorMessage.value = e.message
                    _isLoading.value = false
                }
                .collect { todoList ->
                    _todos.value = todoList.sortedWith(compareBy({ it.isDone }, { it.dueDateMillis }))
                    _isLoading.value = false
                }
        }
    }

    fun addTodo(todo: DataModel) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.addTodo(todo)
            result.onSuccess { newId ->
                val newTodo = todo.copy(id = newId)
                if (newTodo.dueDateMillis > System.currentTimeMillis() && !newTodo.isDone) {
                    alarmScheduler.schedule(newTodo)
                }
            }.onFailure {
                _errorMessage.value = it.message
            }
            _isLoading.value = false
        }
    }

    fun updateTodo(todo: DataModel) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.updateTodo(todo)
            result.onSuccess {
                if (todo.isDone || todo.dueDateMillis <= System.currentTimeMillis()) {
                    alarmScheduler.cancel(todo)
                } else {
                    alarmScheduler.schedule(todo)
                }
            }.onFailure {
                _errorMessage.value = it.message
            }
            _isLoading.value = false
        }
    }

    fun deleteTodo(todo: DataModel) {
        viewModelScope.launch {
            _isLoading.value = true
            val result = repository.deleteTodo(todo.id)
            result.onSuccess {
                alarmScheduler.cancel(todo)
            }.onFailure {
                _errorMessage.value = it.message
            }
            _isLoading.value = false
        }
    }

    fun toggleTodoStatus(todo: DataModel) {
        val updatedTodo = todo.copy(isDone = !todo.isDone)
        updateTodo(updatedTodo)
    }

    fun clearError() {
        _errorMessage.value = null
    }
}
