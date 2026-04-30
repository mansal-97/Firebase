package com.walmart.labs.firebasepractice

import com.walmart.labs.firebasepractice.data.UserDTO
import com.walmart.labs.firebasepractice.domain.User

sealed class UiState {

    object Loading : UiState()

    data class Success(val user: List<User>) : UiState()

    data class Error(val message: String) : UiState()
}