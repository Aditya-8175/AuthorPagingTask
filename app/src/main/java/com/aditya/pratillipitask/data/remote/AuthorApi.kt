package com.aditya.pratillipitask.data.remote

import kotlinx.coroutines.delay


object AuthorApi {

    private var callCount = 0

    private val allAuthors = listOf(
        Author(1, "Steve", false),
        Author(2, "John", false),
        Author(3, "Mary", false),
        Author(4, "Alex", false),
        Author(5, "David", false),
        Author(6, "Emma", false),
        Author(7, "Liam", false),
        Author(8, "Olivia", false),
        Author(9, "Sophia", false),
        Author(10, "James", false),
        Author(11, "James", false),
        Author(12, "Steve", false),
        Author(13, "John", false),

        Author(14, "Alex", false),
        Author(15, "David", false),
        Author(16, "Emma", false),
        Author(17, "Liam", false),
        Author(18, "Olivia", false),
        Author(19, "Sophia", false),
        Author(220, "James", false),
        Author(21, "Steve", false),
        Author(22, "John", false),
        Author(23, "Mary", false),
        Author(24, "Alex", false),
        Author(25, "David", false),
        Author(26, "Emma", false),
        Author(27, "Liam", false),
        Author(28, "Olivia", false),
        Author(29, "Sophia", false),
        Author(30, "James", false),
        Author(31, "Steve", false),
        Author(32, "John", false),
        Author(33, "Mary", false),
        Author(34, "Alex", false),
        Author(35, "David", false),
        Author(36, "Emma", false),
        Author(37, "Liam", false),
        Author(38, "Olivia", false),
        Author(39, "Sophia", false),
        Author(40, "James", false),
        Author(41, "Steve", false),
        Author(42, "John", false),
        Author(43, "Mary", false),
        Author(44, "Alex", false),
        Author(45, "David", false),
        Author(46, "Emma", false),
        Author(47, "Liam", false),
        Author(48, "Olivia", false),
        Author(49, "Sophia", false),
        Author(50, "James", false),
    )

    /** Simulated paginated API */
    suspend fun getAuthors(page: Int, pageCount: Int): List<Author> {
        delay(1000) // simulate network delay

        callCount++
        if (callCount % 10 == 0) {
            // fail once every 10 pages for testing
            throw Exception("Simulated network error")
        }

        val fromIndex = (page - 1) * pageCount
        if (fromIndex >= allAuthors.size) return emptyList()

        val toIndex = minOf(fromIndex + pageCount, allAuthors.size)
        return allAuthors.subList(fromIndex, toIndex)
    }
}

