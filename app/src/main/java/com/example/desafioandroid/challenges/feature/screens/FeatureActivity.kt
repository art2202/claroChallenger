package com.example.desafioandroid.challenges.feature.screens

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.desafioandroid.challenges.feature.CommentResponse
import com.example.desafioandroid.challenges.feature.CommentsService
import com.example.desafioandroid.challenges.feature.UserItemView
import com.example.desafioandroid.challenges.feature.mainModule
import com.example.desafioandroid.challenges.feature.viewModel.FeatureViewModel
import kotlinx.coroutines.*
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.context.GlobalContext.startKoin

class FeatureActivity : ComponentActivity() {


    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startKoin {
            androidContext(this@FeatureActivity)
            modules(mainModule)
        }
        val featureViewModel : FeatureViewModel by viewModel()

        setContent {

            var screens : Screens by remember { mutableStateOf(Screens.HOME) }
            val uiState = featureViewModel.commentsState.collectAsState()
            val coroutine = rememberCoroutineScope()

            LaunchedEffect(Unit) {
                featureViewModel.getAllComments()
            }

            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(if(screens == Screens.HOME) "Comentários" else "Favoritos") },
                        navigationIcon = {
                            if(screens == Screens.FAVORITES) {
                                IconButton(onClick = { screens = Screens.HOME }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                                }
                            }
                        },
                        actions = {
                            if(screens == Screens.HOME) {
                                IconButton(onClick = { screens = Screens.FAVORITES }) {
                                    Icon(Icons.Default.Star, contentDescription = "Favoritos")
                                }
                            }
                        }
                    )
                }
            ) {

                when(screens){
                    Screens.HOME -> {
                        LazyColumn(contentPadding = it) {
                            items(uiState.value) { comment ->
                                CommentItem(comment = comment, onFavoriteClick = {
                                    coroutine.launch {
                                        featureViewModel.insertComment(comment)
                                    }
                                })
                            }
                        }
                    }
                    Screens.FAVORITES -> {
                        CommentsListScreen()
                    }

                }


            }
        }
    }
}

@Composable
fun CommentItem(comment: CommentResponse, onFavoriteClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onFavoriteClick() }
            .padding(8.dp)
    ) {
        AndroidView(factory = { context ->
            UserItemView(context).apply {
                setUserName(comment.name)
                setUserEmail(comment.email)
                setOnFavoriteClickListener {
                    onFavoriteClick()
                }
            }
        })

        Spacer(modifier = Modifier.height(4.dp))
        Divider()
    }
}
