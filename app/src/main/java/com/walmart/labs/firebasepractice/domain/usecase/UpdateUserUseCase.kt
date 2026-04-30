package com.walmart.labs.firebasepractice.domain.usecase

import com.walmart.labs.firebasepractice.data.UserDTO
import com.walmart.labs.firebasepractice.domain.Repository
import com.walmart.labs.firebasepractice.domain.User


class UpdateUserUseCase(private val repo: Repository) {
    suspend operator fun invoke(user: User) {
        repo.updateUser(user)
    }
}