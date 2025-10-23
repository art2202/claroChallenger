package com.example.desafioandroid.challenges.feature.useCase

import com.example.desafioandroid.challenges.feature.repository.CommentRepository

class GetFavoriteCommentsUseCase(private val repository: CommentRepository) {

    suspend operator fun invoke() = repository.getFavoritesComments()
}