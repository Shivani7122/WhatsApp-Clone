package com.sharkdroid.whatsappclone.models
/*
data class Message(
    val messageId: String = "",
    val senderId: String = "",
    val receiverId: String = "",
    val message: String = "",
    val senderPhoneNumber : String = "",
    val timestamp: Long = System.currentTimeMillis()
)*/
data class Message(
    val senderPhoneNumber: String = "",
    val message: String = "",
    val timestamp: Long = 0L
)

