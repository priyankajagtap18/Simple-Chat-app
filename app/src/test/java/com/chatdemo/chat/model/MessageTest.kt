package com.chatdemo.chat.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class MessageTest {

    @Test
    fun `messages with same id are equal`() {
        val a = Message(id = 1, text = "Hello", sender = Sender.USER)
        val b = Message(id = 1, text = "Hello", sender = Sender.USER)
        assertEquals(a, b)
    }

    @Test
    fun `messages with different ids are not equal`() {
        val a = Message(id = 1, text = "Hello", sender = Sender.USER)
        val b = Message(id = 2, text = "Hello", sender = Sender.USER)
        assertNotEquals(a, b)
    }

    @Test
    fun `sender distinguishes user from bot`() {
        val user = Message(id = 1, text = "Hi", sender = Sender.USER)
        val bot = Message(id = 2, text = "Hi", sender = Sender.BOT)
        assertNotEquals(user.sender, bot.sender)
    }
}
