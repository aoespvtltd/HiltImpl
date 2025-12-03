package com.pshashank.hiltimpl.screens.userList

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pshashank.hiltimpl.api.Result
import com.pshashank.hiltimpl.api.UserRepository
import com.pshashank.hiltimpl.dataClasses.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _users = MutableLiveData<UiState<List<User>>>()
    val users: LiveData<UiState<List<User>>> get() = _users

    init {
        // Optional: load on start
        getUsers()
    }

    fun getUsers() {
        viewModelScope.launch {
            _users.value = UiState.Loading
            val result = userRepository.getUsers()
            _users.value = when (result) {
                is Result.Success -> UiState.Success(result.data)
                is Result.Failure -> UiState.Error(result.exception.message ?: "Unknown error")
            }
        }
    }

    fun deleteUser(id: Int) {
        val current = _users.value

        if (current is UiState.Success) {
            val updated = current.data.filter { it.id != id }
            _users.value = UiState.Success(updated)
        }
    }
}

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}