package com.example.foroandroid.data.repository

import com.example.foroandroid.data.model.LoginRequest
import com.example.foroandroid.data.model.User
import com.example.foroandroid.data.remote.ApiService
import com.example.foroandroid.data.remote.RetrofitClient

class AuthRepository(private val api: ApiService = RetrofitClient.api) {

    suspend fun login(email: String, password: String): User? {
        return try {
            api.login(LoginRequest(email, password))
        } catch (e: retrofit2.HttpException) {
            null
        } catch (e: Exception) {
            null
        }
    }

    suspend fun register(user: User): String? {
        return try {
            api.register(user)
        } catch (e: retrofit2.HttpException) {
            e.response()?.errorBody()?.string() // mensaje de error del backend
        } catch (e: Exception) {
            "Error de conexión"
        }
    }
}