package com.chatdemo.chat.model

data class Message(
    val id: Long,
    val text: String,
    val sender: Sender,
    val timestamp: Long = System.currentTimeMillis(),
)

enum class Sender { USER, BOT }
