package com.example.desafioandroid.challenges.feature.useCase

import com.example.desafioandroid.challenges.feature.CommentResponse
import com.example.desafioandroid.challenges.feature.repository.CommentRepository

class GetAllCommentsUseCase(private val repository: CommentRepository) {

    suspend operator fun invoke() : List<CommentResponse> = repository.getAllComments()
}