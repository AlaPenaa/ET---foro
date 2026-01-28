package com.example.foroandroid.screens.home

import com.example.foroandroid.data.model.Post

data class PostUiState(
    val isLoading:Boolean = false,
    val posts: List<Post> =emptyList(),
    val error: String? = null
)
