package com.example.desafioandroid.challenges.feature.useCase

import com.example.desafioandroid.challenges.feature.CommentResponse
import com.example.desafioandroid.challenges.feature.FavoriteComment
import com.example.desafioandroid.challenges.feature.repository.CommentRepository

class InsertCommentUseCase(private val repository: CommentRepository) {

    suspend operator fun invoke(favoriteComment: CommentResponse){
        repository.insertComment(favoriteComment)
    }
}