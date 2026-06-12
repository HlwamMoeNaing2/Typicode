package mm.com.wave.intern.typicode.data.service

import mm.com.wave.intern.typicode.data.model.Post
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("posts")
    suspend fun getPosts(): List<Post>


    // //TODO
    @GET("posts/{id}")
    suspend fun getPostById(@Path("id") id: Int): Post

}