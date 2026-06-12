package mm.com.wave.intern.typicode.repo

import mm.com.wave.intern.typicode.data.model.Post
import mm.com.wave.intern.typicode.data.service.ApiService
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val apiService: ApiService
):PostRepository{
    override suspend fun fetchPosts(): List<Post> {
        return apiService.getPosts()
    }

    //TODO

    override suspend fun fetchPostById(id: Int): Post {
        return apiService.getPostById(id)
    }
}