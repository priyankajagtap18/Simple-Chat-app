package com.chatdemo.chat.repository

import com.chatdemo.chat.model.Message
import com.chatdemo.chat.model.Sender
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject

interface ChatRepository {
    val messages: Flow<List<Message>>
    fun addMessage(text: String, sender: Sender): Message
}


class ChatRepositoryImpl @Inject constructor() : ChatRepository {

    //Thread-safe operations and supports atomic operations such as incrementAndGet()
    private val nextId = AtomicLong(0)
    private val _messages = MutableStateFlow<List<Message>>(emptyList())
    override val messages: Flow<List<Message>> = _messages.asStateFlow()

    override fun addMessage(text: String, sender: Sender): Message {
        val message = Message(id = nextId.incrementAndGet(), text = text, sender = sender)
        _messages.value += message
        return message
    }

}

