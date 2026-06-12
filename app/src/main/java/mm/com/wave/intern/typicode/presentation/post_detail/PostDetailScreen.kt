package mm.com.wave.intern.typicode.presentation.post_detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import mm.com.wave.intern.typicode.data.utils.LifecycleLogger
import mm.com.wave.intern.typicode.presentation.widgets.PostDetailContent

@Composable
fun PostDetailScreen(
    postId: Int,
    detailViewModel: PostDetailViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    LifecycleLogger("#PostDetailScreen Arg $postId")

    val post by detailViewModel.post.collectAsState()
    val loading by detailViewModel.loading.collectAsState()

    LaunchedEffect(postId) {
        detailViewModel.getPostDetail(postId)
    }

    PostDetailContent(
        post = post,
        isLoading = loading,
        onBackClick = onBackClick,
        modifier = modifier
    )
}
