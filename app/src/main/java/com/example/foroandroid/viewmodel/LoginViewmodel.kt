package com.example.foroandroid.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foroandroid.data.model.User
import com.example.foroandroid.data.repository.AuthRepository
import com.example.foroandroid.screens.login.LoginUiState
import com.example.foroandroid.session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewmodel(
    private val repository: AuthRepository = AuthRepository()
): ViewModel(){
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun login(email: String, password: String, onSuccess: (User) -> Unit) {
        viewModelScope.launch {
            val user = repository.login(email, password)
            if (user != null) {
                _error.value = null
                SessionManager.currentUser = user
                onSuccess(user)
            } else {
                _error.value = "Usuario o contraseña incorrecta"
            }
        }
    }
}