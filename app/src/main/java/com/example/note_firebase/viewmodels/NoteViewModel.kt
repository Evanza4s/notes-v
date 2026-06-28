package com.example.note_firebase.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_firebase.models.NoteModel
import com.example.note_firebase.repositories.NoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class NoteViewModel : ViewModel() {
    private val repository = NoteRepository()

    private val _notes = MutableStateFlow<List<NoteModel>>(emptyList())
    val notes: StateFlow<List<NoteModel>> = _notes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadNotes() {
        _isLoading.value = true
        viewModelScope.launch {
            repository.getNotesFlow()
                .catch { e ->
                    _error.value = e.message
                    _isLoading.value = false
                }
                .collect { noteList ->
                    _notes.value = noteList.sortedByDescending { it.timestamp }
                    _isLoading.value = false
                }
        }
    }

    fun addNote(note: NoteModel) {
        viewModelScope.launch {
            repository.addNote(note)
        }
    }

    fun updateNote(note: NoteModel) {
        viewModelScope.launch {
            val updatedNote = note.copy(timestamp = System.currentTimeMillis())
            repository.updateNote(updatedNote)
        }
    }

    fun deleteNote(note: NoteModel) {
        viewModelScope.launch {
            repository.deleteNote(note.id)
        }
    }

    fun clearError() {
        _error.value = null
    }
}
