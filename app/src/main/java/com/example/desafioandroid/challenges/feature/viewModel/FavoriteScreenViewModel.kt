package com.example.desafioandroid.challenges.feature.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.desafioandroid.challenges.feature.CommentResponse
import com.example.desafioandroid.challenges.feature.useCase.GetFavoriteCommentsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FavoriteScreenViewModel(
    private val getFavoriteCommentsUseCase: GetFavoriteCommentsUseCase
) : ViewModel(){

    val uiState = MutableStateFlow<List<CommentResponse>>(listOf())

    fun getFavoriteComments() {
        viewModelScope.launch {
            withContext(Dispatchers.IO){
                val result = getFavoriteCommentsUseCase.invoke()
                uiState.value = result
            }
        }
    }
}