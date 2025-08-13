package com.sharkdroid.whatsappclone.presentation.loginscreen

import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.viewmodels.AuthState
import com.sharkdroid.whatsappclone.viewmodels.PhoneAuthViewModel
/*
@Composable
fun LoginScreen(
    navHostController: NavHostController,
    viewModel: PhoneAuthViewModel // Inject ViewModel
) {
    var otp by remember { mutableStateOf("") }
    val authState by viewModel.authState.collectAsState()
    val context = LocalContext.current

    var timer by remember { mutableStateOf(30) }
    val isResendEnabled = timer <= 0

    LaunchedEffect(timer) {
        if (timer > 0) {
            kotlinx.coroutines.delay(1000L)
            timer -= 1
        }
    }

    Scaffold(

    ) { padding ->
        Column(
            modifier = Modifier
                .background(Color.White)
                .padding(padding)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.whatsapp_icon), // Add your drawable logo resource here
                contentDescription = "WhatsApp Logo",
                modifier = Modifier
                    .padding(top = 32.dp)
                    .size(120.dp)
            )

            // Text Section
            Column(
                modifier = Modifier.padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Welcome to WhatsApp",
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Enter your OTP to get started",
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            // otp Number Input
            OutlinedTextField(
                value = otp,
                onValueChange = { otp = it },
                label = { Text("OTP") },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_phone_iphone_24),
                        contentDescription = "Phone Icon"
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            // Verify Button
            Button(
                onClick = {
                    /*if (otp.isEmpty() || otp.length != 6) {
                        Toast.makeText(context, "Please enter a valid OTP", Toast.LENGTH_SHORT).show()
                    } else {
                        viewModel.verifyCode(otp)
                    }*/
                    viewModel.verifyCode(otp)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 32.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(Color(0xFF25D366)) // WhatsApp green
            ) {
                Text(
                    text = "Verify",
                    color = Color.White
                )
            }

            // Resend Code Button
            Button(
                onClick = {
                    viewModel.resendCode("+1234567890", context as Activity) // Pass the user's phone number and activity
                    timer = 30
                },
                enabled = isResendEnabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.buttonColors(Color.Gray)
            ) {
                Text("Resend Code", color = Color.White)
            }
        }

    }

    // Observe Authentication State
    /*when (authState) {
        is AuthState.CodeSent -> {
            Log.d("PhoneAuth", "Code sent successfully.")
            // Proceed to the OTP input UI
        }
        is AuthState.Success -> {
            Log.d("PhoneAuth", "Login Successful.")
            navHostController.navigate(Routes.HomeScreen)
        }
        is AuthState.Error -> {
            Toast.makeText(context, (authState as AuthState.Error).message, Toast.LENGTH_SHORT).show()
        }
        else -> Unit
    }*/

    // Observe Authentication State
    when (authState) {
        is AuthState.Success -> {
            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
            navHostController.navigate(Routes.HomeScreen)
        }
        is AuthState.Error -> {
            Toast.makeText(context, (authState as AuthState.Error).message, Toast.LENGTH_SHORT).show()
        }
        else -> Unit
    }
}


 */