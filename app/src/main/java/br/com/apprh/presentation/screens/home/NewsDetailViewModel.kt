package br.com.apprh.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Post
import br.com.apprh.domain.repository.FeedRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NewsDetailUiState(
    val post: Post? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class NewsDetailViewModel @Inject constructor(
    private val feedRepository: FeedRepository
) : ViewModel() {

    private val _state = MutableStateFlow(NewsDetailUiState())
    val state = _state.asStateFlow()

    fun loadPost(postId: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when (val result = feedRepository.getPostById(postId)) {
                is NetworkResult.Success -> _state.update { it.copy(post = result.data, isLoading = false) }
                is NetworkResult.Error -> _state.update { it.copy(error = result.message, isLoading = false) }
                else -> {}
            }
        }
    }

    fun toggleLike() {
        val post = _state.value.post ?: return
        viewModelScope.launch {
            val newLiked = !post.isLiked
            val newCount = if (newLiked) post.likesCount + 1 else post.likesCount - 1
            _state.update { it.copy(post = post.copy(isLiked = newLiked, likesCount = newCount)) }
            if (newLiked) feedRepository.likePost(post.id) else feedRepository.unlikePost(post.id)
        }
    }

    fun toggleFavorite() {
        val post = _state.value.post ?: return
        viewModelScope.launch {
            val newFavorited = !post.isFavorited
            _state.update { it.copy(post = post.copy(isFavorited = newFavorited)) }
            if (newFavorited) feedRepository.favoritePost(post.id) else feedRepository.unfavoritePost(post.id)
        }
    }
}
