package com.aditya.pratillipitask.domain.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.aditya.pratillipitask.data.paging.AuthorPagingSource
import com.aditya.pratillipitask.data.remote.Author
import com.aditya.pratillipitask.data.remote.AuthorApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.delay
import javax.inject.Inject

class AuthorRepository @Inject constructor(
    private val api: AuthorApi
){

    private var followSuccessCount = 0

    fun getAuthors(): Flow<PagingData<Author>> {

        return Pager(
            PagingConfig(pageSize = 10)
        ) {
            AuthorPagingSource(api)
        }.flow
    }
    suspend fun toggleFollow(author: Author): Result<Author> {
        delay(3000) // dummy network latency (3 seconds)

        followSuccessCount++
        return if (followSuccessCount % 4 == 0) {
            Result.failure(Exception("Server error, please try again"))
        } else {
            Result.success(author.copy(isFollow = !author.isFollow))
        }
    }
}
