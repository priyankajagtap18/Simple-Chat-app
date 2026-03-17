package com.chatdemo.chat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chatdemo.chat.model.Message
import com.chatdemo.chat.model.Sender
import com.chatdemo.chat.repository.ChatRepository
import com.chatdemo.chat.util.ChatMessageSource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository,
    private val chatMessageSource: ChatMessageSource,
) : ViewModel() {

    private var _messages: MutableStateFlow<List<Message>> = MutableStateFlow(emptyList())
    val message: StateFlow<List<Message>> get() = _messages

    init {

        viewModelScope.launch {
            repository.messages.collect {
                _messages.value = (it)
            }
        }
    }

    fun sendMessage(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return

        repository.addMessage(trimmed, Sender.USER)
        scheduleReply(trimmed)
    }

    private fun scheduleReply(userMessage: String) {
        viewModelScope.launch {
            delay(REPLY_DELAY_MILLIS)
            repository.addMessage(chatMessageSource.replyTo(userMessage), Sender.BOT)
        }
    }

    companion object {
        const val REPLY_DELAY_MILLIS = 5000L
    }

}
