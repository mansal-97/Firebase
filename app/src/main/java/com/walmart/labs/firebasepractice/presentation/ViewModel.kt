package com.walmart.labs.firebasepractice.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.walmart.labs.firebasepractice.UiState
import com.walmart.labs.firebasepractice.data.UserDTO
import com.walmart.labs.firebasepractice.domain.User
import com.walmart.labs.firebasepractice.domain.usecase.UserUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModel @Inject constructor(private val userUseCases: UserUseCases) : ViewModel() {

    private val _userState = MutableStateFlow<UiState>(UiState.Loading)
    val userState = _userState.asStateFlow()
    init {
        getUsers()
    }
    fun getUsers(){
        viewModelScope.launch {
            _userState.value = UiState.Loading
            try{
                userUseCases.getUsersUseCase(onSuccess = {
                    _userState.value = UiState.Success(it)
                }, onError = {
                    _userState.value = UiState.Error(it)
                })

            }catch (e: Exception){
                e.message?: "Failed to load users"
            }
        }
    }
    fun addUser(user: User){
        viewModelScope.launch {
            _userState.value = UiState.Loading
            try{
                userUseCases.addUserUseCase(user)
            }catch(e: Exception){
                _userState.value = UiState.Error("Cannot add User")
            }
        }
    }
    fun deleteUser(userId: String){
        viewModelScope.launch {
            try {
                userUseCases.deleteUserUseCase(userId)
            }catch (e: Exception){
                _userState.value = UiState.Error("Delete User Failed")
            }
        }
    }
    fun updateUser(user: User){
        viewModelScope.launch {
            viewModelScope.launch {
                try {
                    userUseCases.updateUserUseCase(user)
                }catch (e: Exception){
                    _userState.value = UiState.Error("Delete User Failed")
                }
            }

        }
    }

}