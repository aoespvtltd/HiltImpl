package com.pshashank.hiltimpl.api

//import com.pshashank.hiltimpl.dataClasses.User.toUser
import com.pshashank.hiltimpl.dataClasses.LoginResponse
import com.pshashank.hiltimpl.dataClasses.User
import javax.inject.Inject

interface UserRepository {
    suspend fun getUsers(): Result<List<User>>
    suspend fun getUserById(id: Int): Result<User>
    suspend fun saveUser(user: User): Result<Unit>

    suspend fun loginUser(username: String, password: String) : Result<LoginResponse>
}

class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
//    private val userDao: UserDao // If using Room
) : UserRepository {

    override suspend fun getUsers(): Result<List<User>> {
        return try {
            val response = apiService.getUsers()
            Result.Success(response.users.map { it?.toUser() ?: null }.filterNotNull())
//            Result.Success(response.users.mapNotNull { it?.toUser() })
        } catch (e: Exception) {
            Result.Failure(e)
        }
    }

    override suspend fun getUserById(id: Int): Result<User> {
        return try {
            val response = apiService.getUserById(id)
            Result.Success(response.toUser())
        } catch (e: Exception) {
            Result.Failure(e)
        }
    }

    override suspend fun saveUser(user: User): Result<Unit> {
        return try {
            val request = UserRequest(user.firstName, user.email)
            apiService.createUser(request)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Failure(e)
        }
    }

    override suspend fun loginUser(username: String, password: String): Result<LoginResponse> {
        return try {
            val response = apiService.loginUser(username, password)
            Result.Success(response)
        }catch (e: Exception){
            Result.Failure(e)
        }
    }
}

//private



