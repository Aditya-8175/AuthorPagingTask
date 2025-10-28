package com.aditya.pratillipitask.domain.usecase

import com.aditya.pratillipitask.data.remote.Author
import com.aditya.pratillipitask.domain.repository.AuthorRepository

class FollowUnfollowUseCase(private val repository: AuthorRepository) {
    suspend operator fun invoke(author: Author) = repository.toggleFollow(author)
}