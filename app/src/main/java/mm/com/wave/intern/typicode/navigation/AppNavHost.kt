package mm.com.wave.intern.typicode.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import mm.com.wave.intern.typicode.data.model.Post
import mm.com.wave.intern.typicode.presentation.post_detail.PostDetailScreen
import mm.com.wave.intern.typicode.presentation.post_list.PostScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.PostList.route
    ) {

        composable(Screen.PostList.route) {
            PostScreen(
                navController = navController
//                onPostClick = { id ->
//                    navController.navigate(Screen.PostDetail.createRoute(id))
//                }
            )
        }

        composable(
            route = Screen.PostDetail.route,
            arguments = listOf(navArgument("postId") {
                type = NavType.IntType
            })
        ) { backStackEntry ->

            val postId = backStackEntry.arguments?.getInt("postId") ?: 1

            val samplePost = Post(
                userId = 1,
                id = 2,
                title = "qui est esse",
                body = "est rerum tempore vitae sequi sint nihil reprehenderit. " +
                        "dolor beatae ea dolores neque ea illum odio provident.",
            )

           PostDetailScreen(postId = postId,
               onBackClick = {
                   navController.popBackStack()
               })
        }
    }
}