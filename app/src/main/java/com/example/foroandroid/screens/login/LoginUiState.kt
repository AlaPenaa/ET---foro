package com.example.foroandroid.screens.login

import com.example.foroandroid.data.model.User

data class LoginUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
