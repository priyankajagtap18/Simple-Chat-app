package com.chatdemo.chat.util

import javax.inject.Inject

interface ChatMessageSource {
    fun replyTo(userMessage: String): String
}

class ChatMessageSourceImpl @Inject constructor() : ChatMessageSource {
    private val replies = listOf(
        "Hello",
        "How are you doing?",
        "How may I help you",
        "Please tell more about it",
        "Got it!!",
        "That's great",
        "Thank you for visiting us",
        "Please share your feedback",
    )
    private var index = 0

    override fun replyTo(userMessage: String): String = replies[index++ % replies.size]
}
