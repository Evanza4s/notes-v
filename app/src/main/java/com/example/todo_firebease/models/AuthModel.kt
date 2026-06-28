package com.example.todo_firebease.models

import com.google.firebase.database.Exclude

data class AuthModel(
    val uid: String = "",
    val email: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val photoUrl: String = ""
) {
    @get:Exclude
    val fullName: String
        get() = if (lastName.isNotBlank()) "$firstName $lastName" else firstName
}