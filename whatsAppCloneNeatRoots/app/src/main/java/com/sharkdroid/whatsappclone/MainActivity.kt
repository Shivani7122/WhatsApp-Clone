package com.sharkdroid.whatsappclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.firebase.FirebaseApp
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.navigation.WhatsAppNavigator
import com.sharkdroid.whatsappclone.ui.theme.WhatsappCloneTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContent {
            WhatsappCloneTheme {
                WhatsAppNavigator(startDestination = Routes.SplashScreen)
            }
        }

    }
}

