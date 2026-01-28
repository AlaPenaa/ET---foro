package com.example.foroandroid.data.model


data class Post(
    val id:String,
    val title:String,
    val content:String,
    val image:String?,
    val likes: Int
)