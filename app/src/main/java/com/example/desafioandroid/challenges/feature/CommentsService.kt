package com.example.desafioandroid.challenges.feature

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface CommentsService {
    @GET("comments")
    suspend fun getComments(): List<CommentResponse>

    companion object {
        fun create(): CommentsService {
            val retrofit = Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            return retrofit.create(CommentsService::class.java)
        }
    }
}
