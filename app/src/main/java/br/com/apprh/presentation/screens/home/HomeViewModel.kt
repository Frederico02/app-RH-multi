package br.com.apprh.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Post
import br.com.apprh.domain.model.Story
import br.com.apprh.domain.repository.FeedRepository
import br.com.apprh.domain.usecase.feed.GetFeedUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val posts: List<Post> = emptyList(),
    val stories: List<Story> = emptyList(),
    val selectedStory: Story? = null,
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getFeedUseCase: GetFeedUseCase,
    private val feedRepository: FeedRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState(isLoading = true))
    val state = _state.asStateFlow()

    init {
        collectPosts()
        refresh()
    }

    private fun collectPosts() {
        viewModelScope.launch {
            getFeedUseCase().collect { posts ->
                _state.update { it.copy(posts = posts, isLoading = posts.isEmpty() && it.isLoading) }
            }
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true, error = null) }
            feedRepository.getStories().let { result ->
                if (result is NetworkResult.Success) {
                    _state.update { it.copy(stories = result.data) }
                }
            }
            when (val result = feedRepository.refreshPosts()) {
                is NetworkResult.Error -> _state.update { it.copy(error = result.message) }
                else -> {}
            }
            _state.update { it.copy(isRefreshing = false, isLoading = false) }
        }
    }

    fun onStoryClick(storyId: String) {
        val story = _state.value.stories.find { it.id == storyId } ?: return
        _state.update { it.copy(selectedStory = story) }
    }

    fun onNextStory() {
        val current = _state.value.selectedStory ?: return
        val stories = _state.value.stories
        val nextIndex = stories.indexOfFirst { it.id == current.id } + 1
        _state.update { it.copy(selectedStory = stories.getOrNull(nextIndex)) }
    }

    fun onDismissStory() = _state.update { it.copy(selectedStory = null) }

    fun onLikePost(postId: String, isLiked: Boolean) {
        viewModelScope.launch {
            if (isLiked) feedRepository.unlikePost(postId)
            else feedRepository.likePost(postId)
        }
    }

    fun onFavoritePost(postId: String, isFavorited: Boolean) {
        viewModelScope.launch {
            if (isFavorited) feedRepository.unfavoritePost(postId)
            else feedRepository.favoritePost(postId)
        }
    }
}
