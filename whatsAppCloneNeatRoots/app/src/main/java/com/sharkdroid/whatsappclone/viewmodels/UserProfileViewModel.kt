package com.sharkdroid.whatsappclone.presentation.settingsscreen

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.sharkdroid.whatsappclone.models.UserProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.ByteArrayOutputStream
import javax.inject.Inject
import android.util.Base64
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream

@HiltViewModel
class UserProfileViewModel @Inject constructor(
    private val firebaseDatabase: FirebaseDatabase,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    // Expose user profile as a StateFlow
    private val _userProfile = MutableStateFlow<UserProfile?>(null)
    val userProfile: StateFlow<UserProfile?> = _userProfile

    val userId: String
        get() = firebaseAuth.currentUser?.uid ?: ""

    /**
     * Fetch user profile data from Firebase Realtime Database
     */

    fun fetchUserProfile(userId: String) {
        viewModelScope.launch {
            val userRef = firebaseDatabase.reference.child("users").child(userId)
            userRef.get().addOnSuccessListener { dataSnapshot ->
                val profile = dataSnapshot.getValue(UserProfile::class.java)
                profile?.let {
                    // Decode the Base64 image string back to Bitmap if it exists
                    val decodedImage = it.profileImage?.let { base64Image ->
                        decodeBase64ToBitmap(base64Image)
                    }
                    _userProfile.value = it.copy(profileImageBitmap = decodedImage)
                } ?: run {
                    _userProfile.value = null
                }
            }.addOnFailureListener {
                // Handle the error, log it if needed
                _userProfile.value = null
            }
        }
    }

    fun updateUserProfile(name: String, status: String, /*profileImage: Bitmap?*/) {
        val userRef = firebaseDatabase.reference.child("users").child(userId)

        // Convert Bitmap to Base64 if profileImage is provided
        //val encodedImage = profileImage?.let { convertBitmapToBase64(it) }

        val updatedProfile = UserProfile(
            name = name,
            status = status,
            //profileImage= encodedImage,
            phoneNumber = _userProfile.value?.phoneNumber ?: ""
        )
        userRef.setValue(updatedProfile).addOnSuccessListener {
            _userProfile.value = updatedProfile
        }.addOnFailureListener { exception ->
            // Handle failure, you can show a toast or log the error
        }
    }

    /**
     * Convert Bitmap to Base64 String
     */
    private fun convertBitmapToBase64(bitmap: Bitmap): String {
        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream)
        val byteArray = byteArrayOutputStream.toByteArray()
        return Base64.encodeToString(byteArray, Base64.DEFAULT)
    }

    /**
     * Decode Base64 String back to Bitmap
     */
    private fun decodeBase64ToBitmap(base64Image: String): Bitmap {
        val decodedBytes = Base64.decode(base64Image, Base64.DEFAULT)
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
    }

    fun base64ToBitmap(base64String: String): Bitmap? {
        return try {
            val decodedBytes = Base64.decode(base64String, Base64.DEFAULT)
            val inputStream: InputStream = ByteArrayInputStream(decodedBytes)
            BitmapFactory.decodeStream(inputStream)
        } catch (e: IOException) {
            null
        }
    }

}
