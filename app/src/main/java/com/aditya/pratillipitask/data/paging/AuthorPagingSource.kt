package com.aditya.pratillipitask.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.aditya.pratillipitask.data.remote.Author
import com.aditya.pratillipitask.data.remote.AuthorApi


class AuthorPagingSource(
    private val api: AuthorApi = AuthorApi,
    private val pageSize: Int = 10
) : PagingSource<Int, Author>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Author> {
        val page = params.key ?: 1
        return try {
            val authors = api.getAuthors(page, pageSize)
            LoadResult.Page(
                data = authors,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (authors.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Author>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}
