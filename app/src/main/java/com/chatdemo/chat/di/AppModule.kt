package com.chatdemo.chat.di

import com.chatdemo.chat.repository.ChatRepository
import com.chatdemo.chat.repository.ChatRepositoryImpl
import com.chatdemo.chat.repository.MainMenuRepository
import com.chatdemo.chat.repository.MainMenuRepositoryImpl
import com.chatdemo.chat.util.ChatMessageSource
import com.chatdemo.chat.util.ChatMessageSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindChatRepository(impl: ChatRepositoryImpl): ChatRepository

    @Binds
    abstract fun bindMainMenuRepository(impl: MainMenuRepositoryImpl): MainMenuRepository

    @Binds
    @Singleton
    abstract fun bindChatMessageSource(impl: ChatMessageSourceImpl): ChatMessageSource
}
