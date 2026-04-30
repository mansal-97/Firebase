package com.walmart.labs.firebasepractice.domain.usecase

import com.walmart.labs.firebasepractice.data.UserDTO
import com.walmart.labs.firebasepractice.domain.Repository
import com.walmart.labs.firebasepractice.domain.User

class GetUsersUseCase(private val repo: Repository) {
    suspend operator fun invoke(onSuccess:(List<User>)-> Unit, onError: (String) -> Unit)
    = repo.getUsers(onSuccess,onError)
}