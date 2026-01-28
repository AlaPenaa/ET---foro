package com.example.foroandroid.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foroandroid.data.repository.PostRepository
import com.example.foroandroid.screens.home.PostUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewmodel(
    private val repository: PostRepository = PostRepository()
): ViewModel() {
    private val _uiState = MutableStateFlow(PostUiState())
    val uiState: StateFlow<PostUiState> = _uiState

    init{
        loadPosts()
    }

    fun loadPosts(){
        viewModelScope.launch{
            _uiState.value = PostUiState(isLoading = true)
            try{
                val posts = repository.getPost()
                _uiState.value = PostUiState(posts = posts)
            }catch(e: Exception){
                _uiState.value = PostUiState(
                    error = "No se pudo cargar las publicaciones"
                )
            }
        }
    }

    fun likePost(postId: String, userId:String){
        viewModelScope.launch{
            try{
                repository.likePost(postId, userId)
                loadPosts()
            }catch (_: Exception){}
        }
    }
}