package com.walmart.labs.firebasepractice.domain

import com.walmart.labs.firebasepractice.data.UserDTO

interface Repository {

    suspend fun addUser(user: User)

    suspend fun getUsers(onSuccess:(List<User>)-> Unit, onError:(String)-> Unit)

    suspend fun deleteUser(userId: String)

    suspend fun updateUser(user: User)
}