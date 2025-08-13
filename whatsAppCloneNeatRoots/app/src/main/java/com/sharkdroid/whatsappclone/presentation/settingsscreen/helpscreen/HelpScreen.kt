package com.sharkdroid.whatsappclone.presentation.settingsscreen.helpscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R

@Composable
fun HelpScreen(navController: NavHostController) {

    Scaffold (
        topBar = {
            Row (
                modifier = Modifier.fillMaxWidth().background(Color.White),
                verticalAlignment = Alignment.CenterVertically
            ){
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                        contentDescription = "Options",
                        modifier = Modifier.size(24.dp)
                    )
                }

                Text(
                    text = "Help",
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 23.sp,
                )
            }
        }
    ) { it ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .padding(it)
                .background(Color.White)
        ) {

            // Options
            HelpOption(
                title = "FAQs",
                description = "Browse frequently asked questions",
                icon = R.drawable.chat_icon
            ) {
                // Navigate to FAQs Screen
            }

            HelpOption(
                title = "Contact Us",
                description = "Get in touch with our support team",
                icon = R.drawable.baseline_phone_iphone_24
            ) {
                // Navigate to Contact Us Screen
            }

            HelpOption(
                title = "Privacy Policy",
                description = "Read our privacy policy",
                icon = R.drawable.outline_lock_24
            ) {
                // Navigate to Privacy Policy Screen
            }

            HelpOption(
                title = "Terms and Conditions",
                description = "Learn about our terms and conditions",
                icon = R.drawable.baseline_info_outline_24
            ) {
                // Navigate to Terms and Conditions Screen
            }

            HelpOption(
                title = "App Info",
                description = "Version, build info, and more",
                icon = R.drawable.outline_email_24
            ) {
                // Navigate to App Info Screen
            }
        }
    }
}

@Composable
fun HelpOption(
    title: String,
    description: String,
    icon: Int,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier
                    .size(38.dp)
                    .padding(4.dp),
                tint = Color.DarkGray
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                // Title
                Text(
                    text = title,
                    fontSize = 16.sp
                )
                // Description
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}


