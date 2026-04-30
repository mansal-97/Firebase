package com.walmart.labs.firebasepractice.domain.usecase

import com.walmart.labs.firebasepractice.domain.Repository
import com.walmart.labs.firebasepractice.domain.User


class AddUserUseCase(private val repo: Repository) {
    suspend operator fun invoke(user: User) {
        repo.addUser(user)
    }
}
