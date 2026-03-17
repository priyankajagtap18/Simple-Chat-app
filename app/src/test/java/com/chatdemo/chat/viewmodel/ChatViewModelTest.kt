package com.chatdemo.chat.viewmodel

import com.chatdemo.chat.model.Message
import com.chatdemo.chat.model.Sender
import com.chatdemo.chat.repository.ChatRepository
import com.chatdemo.chat.util.ChatMessageSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var chatMessageSource: ChatMessageSource
    private lateinit var chatMRepository: ChatRepository
    private lateinit var viewModel: ChatViewModel

    // Source of truth for the mock repository
    private val repositoryMessagesFlow = MutableStateFlow<List<Message>>(emptyList())

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        chatMessageSource = mock()
        chatMRepository = mock()

        // Mock the flow
        whenever(chatMRepository.messages).thenReturn(repositoryMessagesFlow)
        whenever(chatMessageSource.replyTo(any())).thenReturn("Bot reply")

        // FIX: Ensure addMessage returns a Message object, not Unit
        whenever(chatMRepository.addMessage(any(), any())).thenAnswer { invocation ->
            val text = invocation.getArgument<String>(0)
            val sender = invocation.getArgument<Sender>(1)
            val newMessage = Message(
                id = (repositoryMessagesFlow.value.size + 1).toLong(),
                text = text,
                sender = sender
            )
            // Update the state flow so the ViewModel sees the change
            repositoryMessagesFlow.value += newMessage
            // Return the message object to prevent ClassCastException
            newMessage
        }

        repositoryMessagesFlow.value = emptyList()

        viewModel = ChatViewModel(
            chatMRepository,
            chatMessageSource = chatMessageSource,
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `sendMessage adds user message via repository`() = runTest {
        viewModel.sendMessage("Hello")
        testDispatcher.scheduler.runCurrent()

        val messages = viewModel.message.first()
        assertEquals(1, messages.size)
        assertEquals("Hello", messages[0].text)
        assertEquals(Sender.USER, messages[0].sender)
        verify(chatMRepository).addMessage("Hello", Sender.USER)
    }

    @Test
    fun `blank input is ignored`() = runTest {
        viewModel.sendMessage("   ")
        testDispatcher.scheduler.runCurrent()

        assertTrue(viewModel.message.first().isEmpty())
        verify(chatMRepository, never()).addMessage(any(), any())
    }

    @Test
    fun `input is trimmed before storing`() = runTest {
        viewModel.sendMessage("  Hello  ")
        testDispatcher.scheduler.runCurrent()

        verify(chatMRepository).addMessage("Hello", Sender.USER)
    }

    @Test
    fun `bot reply arrives after delay`() = runTest {
        viewModel.sendMessage("Hi")
        testDispatcher.scheduler.runCurrent() // Emits User message

        // Advance time to trigger the ViewModel's delay(REPLY_DELAY_MILLIS)
        advanceTimeBy(ChatViewModel.REPLY_DELAY_MILLIS + 100)
        testDispatcher.scheduler.runCurrent() // Emits Bot message

        val messages = viewModel.message.first()
        assertEquals(2, messages.size)
        assertEquals("Bot reply", messages[1].text)
        assertEquals(Sender.BOT, messages[1].sender)

        verify(chatMessageSource).replyTo("Hi")
        verify(chatMRepository).addMessage("Bot reply", Sender.BOT)
    }

    @Test
    fun `replyGenerator is called with the user message text`() = runTest {
        viewModel.sendMessage("Ping")
        advanceTimeBy(ChatViewModel.REPLY_DELAY_MILLIS + 100)
        testDispatcher.scheduler.runCurrent()

        verify(chatMessageSource).replyTo("Ping")
    }

}