package com.example.desafioandroid.challenges.feature.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.desafioandroid.challenges.feature.CommentResponse
import com.example.desafioandroid.challenges.feature.useCase.GetAllCommentsUseCase
import com.example.desafioandroid.challenges.feature.useCase.InsertCommentUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.collections.listOf

class FeatureViewModel(
    private val insertCommentUseCase : InsertCommentUseCase,
    private val getAllCommentsUseCase: GetAllCommentsUseCase
) : ViewModel() {

    val commentsState = MutableStateFlow<List<CommentResponse>>(listOf())

    fun getAllComments(){
        viewModelScope.launch {
            withContext(Dispatchers.IO){
                commentsState.value = getAllCommentsUseCase()
            }
        }
    }
    fun insertComment(comment: CommentResponse) {
        viewModelScope.launch {
            withContext(Dispatchers.IO){
                insertCommentUseCase(comment)
            }
        }
    }

}