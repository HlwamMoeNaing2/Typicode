package mm.com.wave.intern.typicode.navigation


sealed class Screen(val route: String) {
    object PostList : Screen("post_list")

    object PostDetail : Screen("posts/{postId}") {
        fun createRoute(postId: Int) = "posts/$postId"
    }


}