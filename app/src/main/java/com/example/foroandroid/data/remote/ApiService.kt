package com.example.foroandroid.data.remote

import com.example.foroandroid.data.model.Comment
import com.example.foroandroid.data.model.CommentRequest
import com.example.foroandroid.data.model.LoginRequest
import com.example.foroandroid.data.model.Post
import com.example.foroandroid.data.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): User

    @POST("auth/register")
    suspend fun register(@Body user: User): String

    @GET("posts")
    suspend fun getPosts(): List<Post>

    @GET("posts/{id}")
    suspend fun getPostById(
        @Path("id") id: String
    ): Post

    /*@POST("posts/{id}/like")
    suspend fun likePost(
        @Path("id")postId:String,
        @Query("userId")userId:String
    )*/

    @POST("posts/{postId}/like")
    suspend fun likePost(
        @Path("postId") postId: String,
        @Query("userId") userId: String
    ): Int

    @GET("comments/posts/{id}")
    suspend fun getComments(
        @Path("id")postId:String
    ): List<Comment>

    @POST("/comments")
    suspend fun addComment(
        @Body request: CommentRequest
    ): Comment
}