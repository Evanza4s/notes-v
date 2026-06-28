package com.example.note_firebase.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.note_firebase.models.AuthModel
import com.example.note_firebase.repositories.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = AuthRepository()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    private val _isSuccess = MutableStateFlow(false)
    val isSuccess: StateFlow<Boolean> = _isSuccess.asStateFlow()

    private val _isLoginLoading = MutableStateFlow(false)
    val isLoginLoading: StateFlow<Boolean> = _isLoginLoading.asStateFlow()

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError.asStateFlow()

    private val _isLoginSuccess = MutableStateFlow(false)
    val isLoginSuccess: StateFlow<Boolean> = _isLoginSuccess.asStateFlow()

    private val _currentUser = MutableStateFlow<AuthModel?>(null)
    val currentUser: StateFlow<AuthModel?> = _currentUser.asStateFlow()

    fun register(email: String, password: String, confirmPassword: String, firstName: String, lastName: String) {
        if (email.isBlank() || password.isBlank() || firstName.isBlank()) {
            _errorMessage.value = "First name, email, and password cannot be empty."
            return
        }
        
        if (password != confirmPassword) {
            _errorMessage.value = "Passwords do not match."
            return
        }
        
        if (password.length < 6) {
            _errorMessage.value = "Password must be at least 6 characters."
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            _isSuccess.value = false

            val result = repository.registerUser(email, password, firstName, lastName)
            
            if (result.isSuccess) {
                _isSuccess.value = true
            } else {
                _errorMessage.value = result.exceptionOrNull()?.message ?: "Unknown error occurred"
            }
            
            _isLoading.value = false
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _loginError.value = "Email and password cannot be empty."
            return
        }

        viewModelScope.launch {
            _isLoginLoading.value = true
            _loginError.value = null
            _isLoginSuccess.value = false

            val result = repository.loginUser(email, password)
            if (result.isSuccess) {
                _isLoginSuccess.value = true
            } else {
                _loginError.value = result.exceptionOrNull()?.message ?: "Login failed"
            }

            _isLoginLoading.value = false
        }
    }

    fun fetchCurrentUser() {
        viewModelScope.launch {
            _currentUser.value = repository.getCurrentUser()
        }
    }

    fun logout() {
        repository.logout()
        _isLoginSuccess.value = false
        _isSuccess.value = false
        _currentUser.value = null
    }
    
    fun clearError() {
        _errorMessage.value = null
        _loginError.value = null
    }
    
    fun resetState() {
        _isSuccess.value = false
        _isLoginSuccess.value = false
    }
}
