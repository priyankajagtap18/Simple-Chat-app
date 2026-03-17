package com.chatdemo.chat.screen

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.chatdemo.chat.model.Message
import com.chatdemo.chat.model.Sender
import com.chatdemo.chat.ui.screen.ChatScreen
import com.chatdemo.chat.viewmodel.ChatViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
class ChatScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private lateinit var mockViewModel: ChatViewModel

    private val messagesFlow = MutableStateFlow<List<Message>>(emptyList())

    @Before
    fun setUp() {
        mockViewModel = mock()
        whenever(mockViewModel.message).thenReturn(messagesFlow)
    }

    @Test
    fun `chatScreen displays title and back button`() {
        val testTitle = "Support Chat"
        composeTestRule.setContent {
            ChatScreen(
                title = testTitle,
                viewModel = mockViewModel,
                onNavigateUp = {}
            )
        }

        // Verify Toolbar Title
        composeTestRule.onNodeWithText(testTitle).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Back").assertIsDisplayed()
    }

    @Test
    fun `back button triggers navigation`() {
        var backClicked = false
        composeTestRule.setContent {
            ChatScreen(
                title = "Chat",
                viewModel = mockViewModel,
                onNavigateUp = { backClicked = true }
            )
        }
        composeTestRule.onNodeWithContentDescription("Back").performClick()
        assert(backClicked)
    }

    @Test
    fun `message list displays user and bot messages`() {
        val testMessages = listOf(
            Message(1, "Hello from User", Sender.USER),
            Message(2, "Hello from Bot", Sender.BOT)
        )
        messagesFlow.value = testMessages
        composeTestRule.setContent {
            ChatScreen(
                title = "Chat",
                viewModel = mockViewModel
            )
        }
        composeTestRule.onNodeWithText("Hello from User").assertIsDisplayed()
        composeTestRule.onNodeWithText("Hello from Bot").assertIsDisplayed()
    }


    @Test
    fun `empty input does not call send message`() {
        composeTestRule.setContent {
            ChatScreen(
                title = "Chat",
                viewModel = mockViewModel
            )
        }
        composeTestRule.onNodeWithContentDescription("Send").performClick()
        verify(mockViewModel, never()).sendMessage("")
    }
}