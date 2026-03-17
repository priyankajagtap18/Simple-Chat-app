package com.chatdemo.chat.repository

import com.chatdemo.chat.model.MenuItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

interface MainMenuRepository {
    val menus: Flow<List<MenuItem>>
}


class MainMenuRepositoryImpl @Inject constructor() : MainMenuRepository {

    private val _menus = MutableStateFlow(
        listOf(
            MenuItem(id = 1, title = "Chat With Us"),
        )
    )

    override val menus: MutableStateFlow<List<MenuItem>> get() = _menus
}
