package com.sharkdroid.whatsappclone.presentation.settingsscreen.invitefriendsscreen

import androidx.compose.foundation.background
import com.sharkdroid.whatsappclone.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun InviteFriendsScreen(navController: NavHostController) {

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
                    text = "Invite Friends",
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

            // Invite Options
            InviteOption(
                icon = R.drawable.whatsapp_icon,
                title = "Invite via WhatsApp",
                description = "Share with your WhatsApp contacts"
            ) {
                // Handle WhatsApp invitation
            }

            InviteOption(
                icon = R.drawable.outline_chat_24,
                title = "Invite via SMS",
                description = "Send an invitation using text message"
            ) {
                // Handle SMS invitation
            }

            InviteOption(
                icon = R.drawable.outline_email_24,
                title = "Invite via Email",
                description = "Share via email to your contacts"
            ) {
                // Handle Email invitation
            }

            InviteOption(
                icon = R.drawable.outline_share_24,
                title = "Share Link",
                description = "Generate a sharable link"
            ) {
                // Handle share link
            }
        }
    }
}

@Composable
fun InviteOption(
    icon: Int,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Circular Icon Background
        Box(
            modifier = Modifier
                .size(48.dp)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier
                    .size(32.dp)
                    .align(Alignment.Center),
                tint = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = Color.Gray
                )
            )
        }
    }
}

