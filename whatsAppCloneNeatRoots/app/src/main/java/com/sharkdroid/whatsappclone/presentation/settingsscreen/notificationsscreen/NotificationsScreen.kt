package com.sharkdroid.whatsappclone.presentation.settingsscreen.notificationsscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R

@Composable
fun NotificationsScreen(navController: NavHostController) {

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
                    text = "Notifications",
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
                .verticalScroll(rememberScrollState())
                .background(Color.White)
        ) {

            // Options
            NotificationOption(
                title = "Conversation tones",
                description = "Play sounds for incoming and outgoing messages.",
                hasToggle = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Messages",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            NotificationOption(
                title = "Notification tone",
                description = "Default (Notification)",
                icon = R.drawable.baseline_tune_24
            )
            NotificationOption(
                title = "Vibrate",
                description = "Default",
                icon = R.drawable.baseline_vibration_24
            )
            NotificationOption(
                title = "Popup notification",
                description = "No popup",
                icon = R.drawable.baseline_notifications_none_24
            )
            NotificationOption(
                title = "Light",
                description = "White",
                icon = R.drawable.outline_light_mode_24
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Groups",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            NotificationOption(
                title = "Notification tone",
                description = "Default (Notification)",
                icon = R.drawable.baseline_tune_24
            )
            NotificationOption(
                title = "Vibrate",
                description = "Default",
                icon = R.drawable.baseline_vibration_24
            )
            NotificationOption(
                title = "Popup notification",
                description = "No popup",
                icon = R.drawable.baseline_notifications_none_24
            )
            NotificationOption(
                title = "Light",
                description = "White",
                icon = R.drawable.outline_light_mode_24
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Calls",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            NotificationOption(
                title = "Ringtone",
                description = "Default (Ringtone)",
                icon = R.drawable.baseline_volume_up_24
            )
            NotificationOption(
                title = "Vibrate",
                description = "Default",
                icon = R.drawable.baseline_vibration_24
            )
        }
    }
}

@Composable
fun NotificationOption(
    title: String,
    description: String,
    icon: Int? = null,
    hasToggle: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier
                    .size(38.dp)
                    .padding(4.dp),
                tint = Color.DarkGray
            )
            Spacer(modifier = Modifier.width(16.dp))
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 16.sp
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }

        if (hasToggle) {
            val isChecked = remember { mutableStateOf(true) }
            Switch(
                checked = isChecked.value,
                onCheckedChange = { isChecked.value = it },
                colors = SwitchDefaults.colors(
                    checkedTrackColor = colorResource(id = R.color.light_green)
                )
            )
        }
    }
}

