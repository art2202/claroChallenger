package com.example.desafioandroid.challenges.feature.repository

import com.example.desafioandroid.challenges.feature.CommentResponse

interface CommentRepository {

    suspend fun insertComment(comment: CommentResponse)

    suspend fun getFavoritesComments(): List<CommentResponse>

    suspend fun getAllComments(): List<CommentResponse>

}