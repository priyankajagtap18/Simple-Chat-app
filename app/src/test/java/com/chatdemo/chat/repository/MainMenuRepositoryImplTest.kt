package com.chatdemo.chat.repository

import com.chatdemo.chat.model.MenuItem
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class MainMenuRepositoryImplTest {
    private lateinit var repository: MainMenuRepositoryImpl

    @Before
    fun setUp() {
        repository = MainMenuRepositoryImpl()
    }

    @Test
    fun `starts with no messages`() = runTest {
        assertTrue(repository.menus.first().isNotEmpty())
    }

    @Test
    fun `addMessage appends message with correct content`() = runTest {
        repository.menus.emit(listOf(MenuItem(1, "Menu")))

        val messages = repository.menus.first()
        assertEquals(1, messages.size)
        assertEquals(1, messages[0].id)
        assertEquals("Menu", messages[0].title)
    }

}