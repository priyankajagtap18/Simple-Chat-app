package com.chatdemo.chat.navigation

import kotlinx.serialization.Serializable

@Serializable
object MenuList

@Serializable
data class Chat(val chatId: Int, val title: String)
