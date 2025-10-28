package com.aditya.pratillipitask.di

import com.aditya.pratillipitask.data.remote.AuthorApi
import com.aditya.pratillipitask.domain.repository.AuthorRepository
import com.aditya.pratillipitask.domain.usecase.FollowUnfollowUseCase
import com.aditya.pratillipitask.domain.usecase.GetAuthorsUseCase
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
    fun provideAuthorApiTest(): AuthorApi = AuthorApi


    @Provides
    @Singleton
    fun provideAuthorRepository(api: AuthorApi) = AuthorRepository(api)

    @Provides
    fun provideGetAuthorsUseCase(repo: AuthorRepository) = GetAuthorsUseCase(repo)

    @Provides
    fun provideFollowUnfollowUseCase(repo: AuthorRepository) = FollowUnfollowUseCase(repo)

}