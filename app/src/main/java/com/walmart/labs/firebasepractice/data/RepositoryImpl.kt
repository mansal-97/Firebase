package com.walmart.labs.firebasepractice.data

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.walmart.labs.firebasepractice.domain.Repository
import com.walmart.labs.firebasepractice.domain.User

class RepositoryImpl(database: FirebaseDatabase) : Repository {

    private val usersRef = database.getReference("users")

    override suspend fun addUser(user: User) {
        val userId = usersRef.push().key ?: return
        usersRef.child(userId).setValue(
            user.copy(id = userId)
        )
    }

    override suspend fun getUsers(onSuccess:(List<User>)-> Unit, onError: (String) ->Unit ) {
        usersRef.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val user = snapshot.children.mapNotNull {
                    it.getValue(User::class.java)
                }
                onSuccess(user)
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error.message)
            }

        })
    }

    override suspend fun deleteUser(userId: String) {
        usersRef.child(userId).removeValue()
    }

    override suspend fun updateUser(user: User) {
        usersRef.child(user.id).setValue(user)
    }


}