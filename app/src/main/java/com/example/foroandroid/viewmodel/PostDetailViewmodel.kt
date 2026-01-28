package com.example.foroandroid.viewmodel

import retrofit2.HttpException
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foroandroid.data.model.Comment
import com.example.foroandroid.data.model.CommentRequest
import com.example.foroandroid.data.model.Post
import com.example.foroandroid.data.remote.ApiService
import com.example.foroandroid.data.remote.RetrofitClient
import com.example.foroandroid.data.repository.PostRepository
import com.example.foroandroid.session.SessionManager
import com.example.foroandroid.session.SessionManager.currentUser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostDetailViewmodel(
    private val repository: PostRepository
): ViewModel() {
    private val _post = MutableStateFlow<Post?>(null)
    val post: StateFlow<Post?> = _post
    private val _comments = MutableStateFlow<List<Comment>>(emptyList())
    val comments: StateFlow<List<Comment>> = _comments
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    private val _likes = MutableStateFlow(0)
    val likes: StateFlow<Int> = _likes

    fun setInitialLikes(value: Int) {
        _likes.value = value
    }

    fun likePost(postId: String, userId: String) {
        viewModelScope.launch {
            try {
                val newLikes = repository.likePost(postId, userId)
                _likes.value = newLikes
                _error.value = null
            } catch (e: HttpException) {
                if (e.code() == 400) {
                    _error.value = "Ya diste like ❤️"
                } else {
                    _error.value = "Error al dar like"
                }
            } catch (e: Exception) {
                _error.value = "Error de conexión"
            }
        }
    }

    fun loadPost(postId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val postData = repository.getPostById(postId)
                _post.value = postData
                _likes.value = postData.likes
                _error.value = null
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = "No se pudo cargar el post"
            }finally {
                _isLoading.value = false
            }
        }
    }

    fun loadComments(postId:String){
        viewModelScope.launch {
            try {
                _comments.value = repository.getComments(postId) // backend: /posts/{id}/comments
            } catch (e: Exception) {
                _error.value = "No se pudieron cargar los comentarios"
            }
        }
    }

    fun addComment(postId:String, author:String, content:String){
        if (content.isBlank()) return
        viewModelScope.launch {
            try{
                val request = CommentRequest(
                    postId = postId,
                    author = author,
                    content = content
                )

                val newComment = repository.addComment(request)
                _comments.value = _comments.value + newComment

            }catch (e: Exception){
                _error.value = "Error al comentar"
            }
        }
    }
}