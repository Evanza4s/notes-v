package com.example.todo_firebease.repositories

import com.example.todo_firebease.models.AuthModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

class AuthRepository {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance("https://to-do-apps-fba29-default-rtdb.asia-southeast1.firebasedatabase.app")
    private val usersRef = database.getReference("users")

    suspend fun registerUser(
        email: String,
        password: String,
        firstName: String,
        lastName: String
    ): Result<AuthModel> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val user = authResult.user
            
            if (user != null) {
                val authModel = AuthModel(
                    uid = user.uid,
                    email = email,
                    firstName = firstName,
                    lastName = lastName,
                    photoUrl = ""
                )

                try {
                    kotlinx.coroutines.withTimeout(5000) {
                        usersRef.child(user.uid).setValue(authModel).await()
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                
                auth.signOut()
                
                Result.success(authModel)
            } else {
                Result.failure(Exception("Failed to create user"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun loginUser(email: String, password: String): Result<Boolean> {
        return try {
            auth.signInWithEmailAndPassword(email, password).await()
            Result.success(true)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    fun logout() {
        auth.signOut()
    }
    
    suspend fun getCurrentUser(): AuthModel? {
        val user = auth.currentUser ?: return null
        return try {
            kotlinx.coroutines.withTimeout(5000) {
                val snapshot = usersRef.child(user.uid).get().await()
                snapshot.getValue(AuthModel::class.java)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            AuthModel(
                uid = user.uid,
                email = user.email ?: "",
                firstName = "User",
                lastName = ""
            )
        }
    }
}
