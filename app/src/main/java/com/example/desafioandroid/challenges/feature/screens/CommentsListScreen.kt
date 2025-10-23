package com.example.desafioandroid.challenges.feature.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import com.example.desafioandroid.challenges.feature.viewModel.FavoriteScreenViewModel
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommentsListScreen() {

    val favoriteScreenViewModel: FavoriteScreenViewModel = koinViewModel()
    val state = favoriteScreenViewModel.uiState.collectAsState()

    LaunchedEffect(key1 = true) {
        favoriteScreenViewModel.getFavoriteComments()
    }
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Favoritos") })
        }
    ) {
        LazyColumn(contentPadding = it) {
            items(state.value) { comment ->
                CommentItem(comment = comment, onFavoriteClick = {})
            }
        }
    }
}