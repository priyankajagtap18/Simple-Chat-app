package com.chatdemo.chat.viewmodel

import com.chatdemo.chat.model.MenuItem
import com.chatdemo.chat.repository.MainMenuRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)

class ConversationListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: MainMenuRepository
    private lateinit var viewModel: MenuListViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = mock()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `exposes conversations from repository`() = runTest {
        val menuItems = listOf(
            MenuItem(id = 1, title = "Hi"),
            MenuItem(id = 2, title = "Hello"),
        )
        whenever(repository.menus).thenReturn(MutableStateFlow(menuItems))
        viewModel = MenuListViewModel(repository)
        testDispatcher.scheduler.runCurrent()

        assertEquals(menuItems, viewModel.menus.first())
    }

    @Test
    fun `starts with empty list before repository emits`() = runTest {
        whenever(repository.menus).thenReturn(MutableStateFlow(emptyList()))
        viewModel = MenuListViewModel(repository)

        assertEquals(emptyList<MenuItem>(), viewModel.menus.first())
    }
}
