package com.sharkdroid.whatsappclone.presentation.settingsscreen.storageanddatascreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R

@Composable
fun StorageAndDataScreen(navController: NavHostController) {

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
                    text = "Storage and Data",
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

            // Manage Storage Option
            StorageAndDataOption(
                title = "Manage Storage",
                description = "Free up space by deleting items",
                icon = R.drawable.outline_storage_24
            ) {
                // Navigate to Manage Storage Screen
            }

            // Network Usage Option
            StorageAndDataOption(
                title = "Network Usage",
                description = "View data and storage usage",
                icon = R.drawable.outline_network_cell_24
            ) {
                // Navigate to Network Usage Screen
            }

            // Auto-download Settings
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Media auto-download",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(vertical = 8.dp)
            )
            StorageAndDataOption(
                title = "When using mobile data",
                description = "No media",
                icon = R.drawable.outline_file_download_24
            ) {
                // Navigate to Mobile Data Download Settings
            }
            StorageAndDataOption(
                title = "When connected on Wi-Fi",
                description = "All media",
                icon = R.drawable.outline_file_download_24
            ) {
                // Navigate to Wi-Fi Download Settings
            }
            StorageAndDataOption(
                title = "When roaming",
                description = "No media",
                icon = R.drawable.outline_file_download_24
            ) {
                // Navigate to Roaming Download Settings
            }

            // Data Usage Settings
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Data usage",
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(vertical = 8.dp)
            )
            StorageAndDataOption(
                title = "Use less data for calls",
                description = "",
                icon = R.drawable.baseline_data_usage_24,
                isSwitch = true
            ) {
                // Handle toggle
            }
        }
    }
}

@Composable
fun StorageAndDataOption(
    title: String,
    description: String,
    icon: Int,
    isSwitch: Boolean = false,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !isSwitch, onClick = onClick)
            .padding(vertical = 12.dp),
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

        Column(
            modifier = Modifier.weight(1f)
        ) {
            // Title
            Text(
                text = title,
                fontSize = 16.sp
            )
            // Description (optional)
            if (description.isNotEmpty()) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        // Switch (if applicable)
        if (isSwitch) {
            var isChecked by remember { mutableStateOf(false) }
            Switch(
                checked = isChecked,
                onCheckedChange = { isChecked = it },
                colors = SwitchDefaults.colors(
                    checkedTrackColor = colorResource(id = R.color.light_green)
                )
            )
        } else {
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = "Forward Arrow",
                tint = Color.Gray
            )
        }
    }
}


