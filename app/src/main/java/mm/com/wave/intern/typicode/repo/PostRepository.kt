package mm.com.wave.intern.typicode.repo

import mm.com.wave.intern.typicode.data.model.Post

interface PostRepository {
    suspend fun fetchPosts(): List<Post>

    //TODO
    suspend fun fetchPostById(id: Int): Post
}