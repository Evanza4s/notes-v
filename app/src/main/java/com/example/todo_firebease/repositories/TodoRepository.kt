package com.example.todo_firebease.repositories

import com.example.todo_firebease.models.DataModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class TodoRepository {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance("https://to-do-apps-fba29-default-rtdb.asia-southeast1.firebasedatabase.app")

    private fun getTodosRef() = auth.currentUser?.let { user ->
        database.getReference("users").child(user.uid).child("todos")
    }

    fun getTodos(): Flow<List<DataModel>> = callbackFlow {
        val ref = getTodosRef()
        if (ref == null) {
            trySend(emptyList())
            close()
            return@callbackFlow
        }

        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val todos = mutableListOf<DataModel>()
                for (child in snapshot.children) {
                    try {
                        val todo = child.getValue(DataModel::class.java)
                        if (todo != null) {
                            todos.add(todo.copy(id = child.key ?: ""))
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
                trySend(todos)
            }

            override fun onCancelled(error: DatabaseError) {
                close(error.toException())
            }
        }

        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    suspend fun addTodo(todo: DataModel): Result<String> {
        val ref = getTodosRef() ?: return Result.failure(Exception("User not logged in"))
        return try {
            val newId = ref.push().key ?: return Result.failure(Exception("Failed to generate key"))
            val newTodo = todo.copy(id = newId)
            ref.child(newId).setValue(newTodo)
            Result.success(newId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateTodo(todo: DataModel): Result<Unit> {
        val ref = getTodosRef() ?: return Result.failure(Exception("User not logged in"))
        return try {
            if (todo.id.isEmpty()) return Result.failure(Exception("Invalid Todo ID"))
            ref.child(todo.id).setValue(todo)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteTodo(todoId: String): Result<Unit> {
        val ref = getTodosRef() ?: return Result.failure(Exception("User not logged in"))
        return try {
            if (todoId.isEmpty()) return Result.failure(Exception("Invalid Todo ID"))
            ref.child(todoId).removeValue()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
