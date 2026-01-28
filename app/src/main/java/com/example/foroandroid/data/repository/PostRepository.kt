package com.example.foroandroid.data.repository

import com.example.foroandroid.data.model.CommentRequest
import com.example.foroandroid.data.model.Post
import com.example.foroandroid.data.remote.RetrofitClient

class PostRepository {
    private val api = RetrofitClient.api

    suspend fun getPost(): List<Post>{
        return api.getPosts()
    }

    suspend fun likePost(postId: String, userId: String): Int {
        return api.likePost(postId, userId)
    }

    suspend fun getPostById(postId: String): Post {
        return RetrofitClient.api.getPostById(postId)
    }

    suspend fun getComments(postId: String) =
        api.getComments(postId)

    suspend fun addComment(request: CommentRequest) =
        api.addComment(request)
}