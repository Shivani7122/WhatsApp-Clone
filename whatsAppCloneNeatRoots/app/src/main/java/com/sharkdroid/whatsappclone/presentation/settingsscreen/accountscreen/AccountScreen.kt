package com.sharkdroid.whatsappclone.presentation.settingsscreen.accountscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R

@Composable
fun AccountScreen(navController: NavHostController) {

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
                    text = "Account",
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 23.sp,
                )
            }
        }
    ) { it ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(horizontal = 16.dp)
                .background(Color.White)
        ) {

            // Account options with descriptions
            AccountOption(
                title = "Privacy",
                description = "Manage your privacy settings",
                icon = R.drawable.outline_lock_24
            ) {
                // Navigate to Privacy Screen
            }
            AccountOption(
                title = "Security",
                description = "Enable or view security features",
                icon = R.drawable.outline_security_24
            ) {
                // Navigate to Security Screen
            }
            AccountOption(
                title = "Two-step verification",
                description = "Add more security to your account",
                icon = R.drawable.outline_verified_user_24
            ) {
                // Navigate to Two-step verification Screen
            }
            AccountOption(
                title = "Change number",
                description = "Change your phone number",
                icon = R.drawable.baseline_phone_iphone_24
            ) {
                // Navigate to Change Number Screen
            }
            AccountOption(
                title = "Request account info",
                description = "Request a report of your account",
                icon = R.drawable.baseline_info_outline_24
            ) {
                // Navigate to Request Account Info Screen
            }
            AccountOption(
                title = "Delete my account",
                description = "Permanently delete your account",
                icon = R.drawable.outline_account_circle_24,
                isDestructive = true
            ) {
                // Navigate to Delete My Account Screen
            }
        }
    }
}

@Composable
fun AccountOption(
    title: String,
    description: String,
    icon: Int,
    isDestructive: Boolean = false,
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
                tint = if (isDestructive) colorResource(id = R.color.vivid_red) else Color.DarkGray
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                // Title
                Text(
                    text = title,
                    fontSize = 16.sp,
                    color = if (isDestructive) colorResource(id = R.color.vivid_red) else MaterialTheme.colorScheme.onBackground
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

