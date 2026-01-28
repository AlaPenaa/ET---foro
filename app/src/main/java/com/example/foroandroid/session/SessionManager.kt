package com.example.foroandroid.session

import com.example.foroandroid.data.model.User

object SessionManager {

    fun login(user: User) {
        currentUser = user
    }
    var currentUser: User? = null

    fun isLoggedIn(): Boolean = currentUser != null

    fun logout() {
        currentUser = null
    }
}