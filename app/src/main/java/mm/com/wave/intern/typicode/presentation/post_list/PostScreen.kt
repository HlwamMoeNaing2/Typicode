package mm.com.wave.intern.typicode.presentation.post_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import mm.com.wave.intern.typicode.data.utils.LifecycleLogger
import mm.com.wave.intern.typicode.navigation.Screen
import mm.com.wave.intern.typicode.presentation.post_list.PostViewModel
import mm.com.wave.intern.typicode.presentation.widgets.PostCard

@Composable
fun PostScreen(viewModel: PostViewModel = hiltViewModel(),navController: NavController) {
    //,onPostClick:(Int)-> Unit
    LifecycleLogger("#PostScreen")

    val posts by viewModel.posts.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

    if (loading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            Text("Loading...")
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(posts) { post ->
                PostCard(post, onClick = {

                    navController.navigate(Screen.PostDetail.createRoute(post.id))


                })

            }
        }
    }
}