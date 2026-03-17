package com.chatdemo.chat.repository

import com.chatdemo.chat.model.Sender
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test


class ChatRepositoryImplTest {

    private lateinit var repository: ChatRepositoryImpl

    @Before
    fun setUp() {
        repository = ChatRepositoryImpl()
    }

    @Test
    fun `starts with no messages`() = runTest {
        assertTrue(repository.messages.first().isEmpty())
    }

    @Test
    fun `addMessage appends message with correct content`() = runTest {
        repository.addMessage("Hello", Sender.USER)

        val messages = repository.messages.first()
        assertEquals(1, messages.size)
        assertEquals("Hello", messages[0].text)
        assertEquals(Sender.USER, messages[0].sender)
    }

    @Test
    fun `messages are ordered by insertion`() = runTest {
        repository.addMessage("First", Sender.USER)
        repository.addMessage("Second", Sender.BOT)
        repository.addMessage("Third", Sender.USER)

        val texts = repository.messages.first().map { it.text }
        assertEquals(listOf("First", "Second", "Third"), texts)
    }

    @Test
    fun `each message receives a unique id`() = runTest {
        repeat(5) { i -> repository.addMessage("msg $i", Sender.USER) }

        val ids = repository.messages.first().map { it.id }
        assertEquals(ids.size, ids.distinct().size)
    }

    @Test
    fun `ids increment across successive messages`() = runTest {
        val first = repository.addMessage("A", Sender.USER)
        val second = repository.addMessage("B", Sender.BOT)

        assertNotEquals(first.id, second.id)
        assertTrue(second.id > first.id)
    }

    @Test
    fun `addMessage returns the stored message`() = runTest {
        val returned = repository.addMessage("Hi", Sender.BOT)
        assertEquals("Hi", returned.text)
        assertEquals(Sender.BOT, returned.sender)
    }
}