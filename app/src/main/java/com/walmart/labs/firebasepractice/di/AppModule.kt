package com.walmart.labs.firebasepractice.di

import com.google.firebase.database.FirebaseDatabase
import com.walmart.labs.firebasepractice.data.RepositoryImpl
import com.walmart.labs.firebasepractice.domain.Repository
import com.walmart.labs.firebasepractice.domain.usecase.AddUserUseCase
import com.walmart.labs.firebasepractice.domain.usecase.DeleteUserUseCase
import com.walmart.labs.firebasepractice.domain.usecase.GetUsersUseCase
import com.walmart.labs.firebasepractice.domain.usecase.UpdateUserUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providesFirebaseDatabase(): FirebaseDatabase{
        return FirebaseDatabase.getInstance()
    }

    @Provides
    @Singleton
    fun providesRepository(database: FirebaseDatabase): Repository{
        return RepositoryImpl(database)
    }

    @Provides
    fun providesAddUserUseCase(repository: Repository): AddUserUseCase{
        return AddUserUseCase(repository)
    }
    @Provides
    fun providesGetUsersUserCase(repository: Repository): GetUsersUseCase{
        return GetUsersUseCase(repository)
    }
    @Provides
    fun providesDeleteUserUseCase(repository: Repository): DeleteUserUseCase {
        return DeleteUserUseCase(repository)
    }
    @Provides
    fun providesUpdateUserUseCase(repository: Repository): UpdateUserUseCase {
        return UpdateUserUseCase(repository)
    }



}