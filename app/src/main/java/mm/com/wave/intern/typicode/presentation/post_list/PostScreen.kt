package mm.com.wave.intern.typicode.presentation.post_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import mm.com.wave.intern.typicode.data.utils.LifecycleLogger
import mm.com.wave.intern.typicode.presentation.post_list.PostViewModel
import mm.com.wave.intern.typicode.presentation.widgets.PostCard

@Composable
fun PostScreen(viewModel: PostViewModel = viewModel(),onPostClick:(Int)-> Unit) {
    LifecycleLogger("#PostScreen")

    val posts by viewModel.posts.collectAsState()
    val loading by viewModel.loading.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadPosts()
    }

    if (loading) {
        Text("Loading...")
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(posts) { post ->
                PostCard(post, onClick = {
                    onPostClick(post.id)
                })

            }
        }
    }
}