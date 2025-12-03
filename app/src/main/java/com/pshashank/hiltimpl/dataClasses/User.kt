package com.pshashank.hiltimpl.dataClasses


data class User(
    val id: Int,
    val firstName: String,
    val email: String
) {
    fun toUser(): User {
        return User(id= id, firstName = firstName, email = email)
    }
}

data class LoginRequest(
    val username: String,
    val password: String
)


data class LoginResponse(
    val accessToken: String,
    val email: String,
    val firstName: String,
    val gender: String,
    val id: Int,
    val image: String,
    val lastName: String,
    val refreshToken: String,
    val username: String
)