package com.example.note_firebase.repositories

import com.example.note_firebase.models.NoteModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class NoteRepository {

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance("https://to-do-apps-fba29-default-rtdb.asia-southeast1.firebasedatabase.app")

    private fun getNotesRef(): DatabaseReference? {
        val user = auth.currentUser
        return if (user != null) {
            database.getReference("notes").child(user.uid)
        } else null
    }

    fun getNotesFlow(): Flow<List<NoteModel>> = callbackFlow {
        val ref = getNotesRef()
        if (ref == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val notes = mutableListOf<NoteModel>()
                for (child in snapshot.children) {
                    try {
                        val note = child.getValue(NoteModel::class.java)
                        if (note != null) {
                            notes.add(note)
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                trySend(notes)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        ref.addValueEventListener(listener)

        awaitClose { ref.removeEventListener(listener) }
    }

    fun addNote(note: NoteModel): Result<String> {
        val ref = getNotesRef() ?: return Result.failure(Exception("User not logged in"))
        return try {
            val newId = ref.push().key ?: return Result.failure(Exception("Failed to generate key"))
            val newNote = note.copy(id = newId)
            ref.child(newId).setValue(newNote)
            Result.success(newId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun updateNote(note: NoteModel): Result<Unit> {
        val ref = getNotesRef() ?: return Result.failure(Exception("User not logged in"))
        return try {
            if (note.id.isEmpty()) return Result.failure(Exception("Invalid Note ID"))
            ref.child(note.id).setValue(note)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun deleteNote(noteId: String): Result<Unit> {
        val ref = getNotesRef() ?: return Result.failure(Exception("User not logged in"))
        return try {
            if (noteId.isEmpty()) return Result.failure(Exception("Invalid Note ID"))
            ref.child(noteId).removeValue()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
