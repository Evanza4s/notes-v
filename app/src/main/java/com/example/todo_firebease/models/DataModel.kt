package com.example.todo_firebease.models

enum class Priority { HIGH, MEDIUM, LOW }

data class DataModel (
    val id: String = "",
    val title: String = "",
    val description: String = "",
    @get:com.google.firebase.database.PropertyName("isDone")
    @set:com.google.firebase.database.PropertyName("isDone")
    var isDone: Boolean = false,
    val dueDateMillis: Long = 0L,
    val priority: Priority = Priority.MEDIUM
)