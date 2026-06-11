package mm.com.wave.intern.typicode.repo

import mm.com.wave.intern.typicode.data.ApiClient
import mm.com.wave.intern.typicode.data.model.Post

class PostRepository {
    suspend fun fetchPosts(): List<Post> {
        return ApiClient.apiService.getPosts()
    }
}