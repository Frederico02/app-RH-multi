package br.com.apprh.domain.usecase.feed

import br.com.apprh.domain.model.Post
import br.com.apprh.domain.repository.FeedRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFeedUseCase @Inject constructor(
    private val feedRepository: FeedRepository
) {
    operator fun invoke(): Flow<List<Post>> = feedRepository.getPosts()
}
