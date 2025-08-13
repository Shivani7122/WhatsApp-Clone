package com.sharkdroid.whatsappclone.presentation.settingsscreen.chatssetting

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun ChatsSetting(navController: NavHostController) {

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
                    text = "Chats",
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

            // Options
            ChatOption(
                title = "Theme",
                description = "Light, Dark, System default",
                icon = R.drawable.baseline_invert_colors_24
            ) {
                // Navigate to Theme Screen
            }

            ChatOption(
                title = "Wallpaper",
                description = "Change chat wallpaper",
                icon = R.drawable.outline_image_24
            ) {
                // Navigate to Wallpaper Screen
            }

            // Media Visibility Toggle
            MediaVisibilityToggle()

            ChatOption(
                title = "Chat Backup",
                description = "Backup your chats to Google Drive",
                icon = R.drawable.outline_backup_24
            ) {
                // Navigate to Chat Backup Screen
            }

            ChatOption(
                title = "Chat history",
                description = "Export or clear your chat history",
                icon = R.drawable.baseline_history_24
            ) {
                // Navigate to Chat History Screen
            }
        }
    }
}

@Composable
fun ChatOption(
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

@Composable
fun MediaVisibilityToggle() {
    var isMediaVisible by remember { mutableStateOf(true) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.outline_visibility_24),
            contentDescription = "Media Visibility",
            modifier = Modifier
                .size(38.dp)
                .padding(4.dp),
            tint = Color.DarkGray
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = "Media visibility",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Show newly downloaded media in your phone's gallery",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }

        Switch(
            checked = isMediaVisible,
            onCheckedChange = { isMediaVisible = it },
            colors = SwitchDefaults.colors(
                checkedTrackColor = colorResource(id = R.color.light_green)
            )
        )
    }
}


