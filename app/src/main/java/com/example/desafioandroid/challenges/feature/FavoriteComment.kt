package com.example.desafioandroid.challenges.feature

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FavoriteComment(
    @PrimaryKey val id: Int,
    val postId: Int,
    val name: String,
    val email: String,
    val body: String,
    val isFavorite : Boolean
)

