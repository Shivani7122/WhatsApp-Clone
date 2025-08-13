package com.sharkdroid.whatsappclone.models

import android.graphics.Bitmap

data class UserProfile(
    val name: String = "",       // User's display name
    val status: String = "",     // User's status or bio
    val profileImage: String? = null,// Optional profile image URL (nullable)
    val phoneNumber: String = "",
    val profileImageBitmap: Bitmap? = null // Decoded Bitmap for UI display

)


