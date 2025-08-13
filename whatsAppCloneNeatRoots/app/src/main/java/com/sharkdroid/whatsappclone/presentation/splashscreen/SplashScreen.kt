package com.sharkdroid.whatsappclone.presentation.splashscreen

import android.app.Activity
import android.os.Build
import android.view.View
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.viewmodels.PhoneAuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    phoneAuthViewModel: PhoneAuthViewModel,
    navController: NavController
) {
    val context = LocalContext.current as Activity

    val window = (context).window

    // Get the color resource directly
    val cinnabarRed = colorResource(id = R.color.white)

    // Set the status bar color
    window.statusBarColor = cinnabarRed.toArgb()

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        // Use light icons on a dark status bar background
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
    }

    LaunchedEffect(Unit) {
        delay(3000)
        if (phoneAuthViewModel.checkIfUserIsSignedIn(context)) {
            navController.navigate(Routes.HomeScreen)
        } else {
            navController.navigate(Routes.WelComeScreen)
        }
    }

    Box(

        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.whatsapp_icon),
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .align(Alignment.Center)
        )


        Column(
            modifier = Modifier.align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            Text(
                text = "From",

                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,

                )

            Row {

                Icon(
                    painter = painterResource(id = R.drawable.meta),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = colorResource(
                        id = R.color.light_green
                    )
                )

                Text(
                    text = " Meta",
                    color = colorResource(id = R.color.light_green),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

        }
    }


}