package com.pshashank.hiltimpl.api

import com.pshashank.hiltimpl.dataClasses.LoginRequest
import com.pshashank.hiltimpl.dataClasses.LoginResponse
import com.pshashank.hiltimpl.dataClasses.User
import com.pshashank.hiltimpl.dataClasses.Users
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("users?limit=10")
    suspend fun getUsers(): Users

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Int): User

    @POST("users")
    suspend fun createUser(@Body user: UserRequest): Users
    @POST("users/login")
    suspend fun loginUser(user: LoginRequest): LoginResponse
}

data class UserRequest (
    val name: String,
    val email: String
)