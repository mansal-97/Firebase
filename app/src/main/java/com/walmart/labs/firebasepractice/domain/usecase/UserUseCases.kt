package com.walmart.labs.firebasepractice.domain.usecase

import javax.inject.Inject

class UserUseCases @Inject constructor(
    val addUserUseCase: AddUserUseCase,
    val getUsersUseCase: GetUsersUseCase,
    val updateUserUseCase: UpdateUserUseCase,
    val deleteUserUseCase: DeleteUserUseCase
)