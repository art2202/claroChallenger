package com.example.desafioandroid.challenges.feature

import com.example.desafioandroid.challenges.feature.repository.CommentRepository
import com.example.desafioandroid.challenges.feature.repository.CommentRepositoryImpl
import com.example.desafioandroid.challenges.feature.useCase.GetAllCommentsUseCase
import com.example.desafioandroid.challenges.feature.useCase.GetFavoriteCommentsUseCase
import com.example.desafioandroid.challenges.feature.useCase.InsertCommentUseCase
import com.example.desafioandroid.challenges.feature.viewModel.FavoriteScreenViewModel
import org.koin.dsl.module
import com.example.desafioandroid.challenges.feature.viewModel.FeatureViewModel
import org.koin.core.module.dsl.viewModel

val mainModule = module {

    single<CommentRepository>{ CommentRepositoryImpl(get()) }
    single { InsertCommentUseCase(get()) }
    single { GetFavoriteCommentsUseCase(get()) }
    single { GetAllCommentsUseCase(get()) }
    viewModel { FeatureViewModel(get(), get()) }
    viewModel { FavoriteScreenViewModel(get()) }
}
