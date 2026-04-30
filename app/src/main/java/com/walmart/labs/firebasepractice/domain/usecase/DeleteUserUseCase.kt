package com.walmart.labs.firebasepractice.domain.usecase

import com.walmart.labs.firebasepractice.domain.Repository


class DeleteUserUseCase(private val repo: Repository) {
    suspend operator fun invoke(userId: String) {
        repo.deleteUser(userId)
    }
}