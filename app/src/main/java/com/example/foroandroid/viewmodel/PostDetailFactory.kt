package com.example.foroandroid.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.foroandroid.data.remote.ApiService
import com.example.foroandroid.data.repository.PostRepository

class PostDetailFactory(
    private val repository: PostRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PostDetailViewmodel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PostDetailViewmodel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}