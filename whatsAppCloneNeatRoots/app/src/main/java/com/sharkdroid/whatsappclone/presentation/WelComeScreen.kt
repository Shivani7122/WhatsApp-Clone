package com.sharkdroid.whatsappclone.presentation

import android.app.Activity
import android.os.Build
import android.view.View
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes

@Composable
fun WelcomeScreen(navController: NavHostController) {

    val context = LocalContext.current
    val window = (context as Activity).window

    // Set the status bar color
    window.statusBarColor = Color.White.toArgb()

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        // Use light icons on a dark status bar background
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.whatsapp_sticker),
            contentDescription = null, modifier = Modifier.size(300.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Welcome WhatsApp", fontSize = 24.sp, fontWeight = FontWeight.SemiBold)

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Text(text = "Read our", color = Color.Gray)

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = "Privacy Policy", color = colorResource(id = R.color.light_green))

            Text(text = "Tap 'Agree and continue' to ", color = Color.Gray)

        }

        Row {

            Text(text = "accept the", color = Color.Gray)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Terms of Service", color = colorResource(id = R.color.light_green))

        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate(Routes.AuthScreen) },
            modifier = Modifier.size(280.dp, height = 43.dp),
            shape = RoundedCornerShape(6.dp),
            colors = ButtonDefaults.buttonColors(colorResource(id = R.color.dark_green))
        ) {

            Text(text = "Agree and Continue", fontSize = 16.sp )

        }

    }

}