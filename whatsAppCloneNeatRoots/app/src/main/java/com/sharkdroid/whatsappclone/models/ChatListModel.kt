package com.sharkdroid.whatsappclone.models

import android.graphics.Bitmap

data class ChatListModel(
    val name: String? = null,
    val phoneNumber: String? = null,
    val image: Bitmap? = null, // URL for the profile image
    val userId: String? = null,
    val time: String? = null,
    val message: String? = null,
    val profileImage: String? = null,// Optional profile image URL (nullable)
    //val profileImageBitmap: Bitmap? = null // Decoded Bitmap for UI display
) {
    constructor() : this( null, null, null, null, null, null, null)
}

