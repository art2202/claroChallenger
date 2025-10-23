package com.example.desafioandroid.challenges.feature.repository

import android.content.Context
import com.example.desafioandroid.challenges.feature.AppDatabase
import com.example.desafioandroid.challenges.feature.CommentResponse
import com.example.desafioandroid.challenges.feature.CommentsService
import com.example.desafioandroid.challenges.feature.FavoriteComment

class CommentRepositoryImpl(private val context: Context) : CommentRepository {

    val db = AppDatabase.getDb(context)
    private val userService = CommentsService.Companion.create()


    override suspend fun insertComment(comment: CommentResponse) {

        db.commentDao().insert(
            FavoriteComment(
                id = comment.id,
                name = comment.name,
                postId = comment.postId,
                email = comment.email,
                body = comment.body,
                isFavorite = true
            )
        )
    }

    override suspend fun getFavoritesComments(): List<CommentResponse> {
        return db.commentDao().getAll().map {
            CommentResponse(
                id = it.id,
                name = it.name,
                postId = it.postId,
                email = it.email,
                body = it.body
            )
        }
    }

    override suspend fun getAllComments(): List<CommentResponse> {
        return userService.getComments()
    }
}