package com.aditya.pratillipitask.ui.feature.Authors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.aditya.pratillipitask.data.remote.Author
import com.aditya.pratillipitask.domain.usecase.FollowUnfollowUseCase
import com.aditya.pratillipitask.domain.usecase.GetAuthorsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthorListViewModel @Inject constructor(
    private val getAuthorsUseCase: GetAuthorsUseCase,
    private val followUnfollowUseCase: FollowUnfollowUseCase
) : ViewModel() {

    val authorData: Flow<PagingData<Author>> = getAuthorsUseCase().cachedIn(viewModelScope)

    private val _uiStates = MutableStateFlow(emptyMap<Int, AuthorUiState>())
    val uiStates: StateFlow<Map<Int, AuthorUiState>> = _uiStates

    private val _uiEvents = MutableSharedFlow<String>()
    val uiEvents = _uiEvents.asSharedFlow()

    fun onFollowClick(author: Author) {
        val current = _uiStates.value[author.id] ?: AuthorUiState()
        _uiStates.value = _uiStates.value + (author.id to current.copy(isLoading = true))

        viewModelScope.launch {
            val result = followUnfollowUseCase(author)

            result.onSuccess { updatedAuthor ->
                _uiStates.value = _uiStates.value + (
                        updatedAuthor.id to AuthorUiState(
                            isLoading = false,
                            isFollowing = updatedAuthor.isFollow
                        )
                        )
                _uiEvents.emit("Success:${updatedAuthor.name}")
            }.onFailure { e ->
                _uiStates.value = _uiStates.value + (author.id to current.copy(isLoading = false))
                _uiEvents.emit("Error:${e.message}")
            }
        }
    }
}

data class AuthorUiState(
    val isLoading: Boolean = false,
    val isFollowing: Boolean = false
)