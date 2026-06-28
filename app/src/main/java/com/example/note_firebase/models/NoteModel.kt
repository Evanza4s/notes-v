package com.example.note_firebase.models

enum class Priority { HIGH, MEDIUM, LOW }

data class NoteModel(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val priority: Priority = Priority.MEDIUM
)