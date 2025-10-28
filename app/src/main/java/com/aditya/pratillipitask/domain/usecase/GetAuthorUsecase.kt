package com.aditya.pratillipitask.domain.usecase

import com.aditya.pratillipitask.domain.repository.AuthorRepository

class GetAuthorsUseCase(private val repository: AuthorRepository) {
    operator fun invoke() = repository.getAuthors()
}


