package mm.com.wave.intern.typicode.data.service

import mm.com.wave.intern.typicode.data.model.Post
import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun getPosts(): List<Post>


    // //TODO

}