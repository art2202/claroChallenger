package com.example.desafioandroid.challenges.feature

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface CommentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(comment: FavoriteComment)

    @Delete
    fun delete(comment: FavoriteComment)

    @Query("SELECT * FROM FavoriteComment")
    fun getAll(): List<FavoriteComment>


    @Query("SELECT * FROM FavoriteComment WHERE isFavorite = 1")
    fun getFavoriteComments(): List<FavoriteComment>

    @Query("SELECT * FROM FavoriteComment WHERE id = :id")
    fun getById(id: Int): FavoriteComment?
}

