package com.chatdemo.chat.screen

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.chatdemo.chat.model.MenuItem
import com.chatdemo.chat.ui.screen.MenuListScreen
import com.chatdemo.chat.ui.theme.ChatAppTheme
import com.chatdemo.chat.viewmodel.MenuListViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import org.robolectric.RobolectricTestRunner


@RunWith(RobolectricTestRunner::class)
class MenuListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var mockViewModel: MenuListViewModel

    private val menusFlow = MutableStateFlow<List<MenuItem>>(emptyList())

    @Before
    fun setUp() {
        mockViewModel = mock()
        whenever(mockViewModel.menus).thenReturn(menusFlow)
    }

    @Test
    fun `app title is displayed in topbar`() {
        composeTestRule.setContent {
            MenuListScreen(
                onMenuClick = {},
                viewModel = mockViewModel
            )
        }
        composeTestRule.onNodeWithText("Chat App", ignoreCase = true).assertIsDisplayed()
    }

    @Test
    fun `menuList displays all items from viewModel`() {
        val testMenus = listOf(
            MenuItem(id = 1, title = "Support Chat"),
        )
        menusFlow.value = testMenus

        composeTestRule.setContent {
            MenuListScreen(
                onMenuClick = {},
                viewModel = mockViewModel
            )
        }

        composeTestRule.onNodeWithText("Support Chat").assertIsDisplayed()
        composeTestRule.onAllNodesWithContentDescription("Chat with us menu")
            .assertCountEquals(1)
    }


    @Test
    fun `display menu title`() {
        val menuItems = listOf(
            MenuItem(id = 1, title = "Support"),
        )
        whenever(mockViewModel.menus).thenReturn(MutableStateFlow(menuItems))
        composeTestRule.setContent {
            ChatAppTheme { MenuListScreen(onMenuClick = { }, mockViewModel) }
        }
        composeTestRule.onNodeWithText("Support").assertIsDisplayed()
    }

    @Test
    fun `clicking menuItem triggers on menu click callback`() {
        val targetMenu = MenuItem(id = 1, title = "Click Me")
        menusFlow.value = listOf(targetMenu)

        var capturedMenuItem: MenuItem? = null

        composeTestRule.setContent {
            MenuListScreen(
                onMenuClick = { capturedMenuItem = it },
                viewModel = mockViewModel
            )
        }

        composeTestRule.onNodeWithText("Click Me").performClick()
        Assert.assertEquals(targetMenu, capturedMenuItem)
    }

    @Test
    fun `emptyList shows nothing in LazyColumn`() {
        menusFlow.value = emptyList()

        composeTestRule.setContent {
            MenuListScreen(
                onMenuClick = {},
                viewModel = mockViewModel
            )
        }
        composeTestRule.onNodeWithContentDescription("Chat with us menu").assertDoesNotExist()
    }

}
