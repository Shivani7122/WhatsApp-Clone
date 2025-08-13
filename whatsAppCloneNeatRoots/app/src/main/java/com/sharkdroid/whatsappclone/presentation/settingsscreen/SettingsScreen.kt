package com.sharkdroid.whatsappclone.presentation.settingsscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.rememberImagePainter
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun SettingsScreen(navHostController: NavHostController,  viewModel: UserProfileViewModel = hiltViewModel(), userProfileViewModel: UserProfileViewModel) {
    var darkModeEnabled by remember { mutableStateOf(false) }

    val userId = viewModel.userId

    val userProfile by viewModel.userProfile.collectAsState()

    LaunchedEffect(userId) {
        viewModel.fetchUserProfile(userId)
    }


    Scaffold(
        topBar = {
            Column {

                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .background(Color.White)
                ) {
                    var isSearching by remember { mutableStateOf(false) }
                    var searchText by remember { mutableStateOf("") }

                    // Row for the title and back button
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.height(60.dp)
                    ) {
                        IconButton(onClick = { navHostController.popBackStack() }) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                                contentDescription = "Back",
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        if (isSearching) {
                            TextField(
                                value = searchText,
                                onValueChange = { searchText = it },
                                placeholder = { Text("Search", color = Color.Gray) },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth(0.8f) // Adjust width for the search field
                                    //.align(Alignment.CenterStart)
                                    .padding(start = 12.dp),
                                colors = TextFieldDefaults.textFieldColors(
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    containerColor = Color.Transparent
                                )
                            )
                        } else {
                            Text(
                                text = "Settings",
                                fontSize = 28.sp,
                                color = Color.Black,
                                modifier = Modifier
                                    .padding(start = 12.dp)
                            )
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        // Icon button for search (or close search if already searching)
                        if (isSearching) {
                            IconButton(onClick = {
                                isSearching = false // Close search mode
                                searchText = ""     // Clear search text
                            }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.cross), // Close icon
                                    contentDescription = null,
                                    Modifier.size(15.dp)
                                )
                            }
                        } else {
                            IconButton(onClick = {
                                isSearching = true // Open search mode
                            }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.search),
                                    contentDescription = "Search",
                                    Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }
                HorizontalDivider()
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
            // Profile Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navHostController.navigate(Routes.ProfileScreen) }
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Profile Picture
                val profileImage = userProfile?.profileImage
                val bitmap = profileImage?.let { userProfileViewModel.base64ToBitmap(it) }

                Image(
                    painter = if (bitmap != null) {
                        rememberImagePainter(bitmap) // Using the decoded Bitmap
                    } else {
                        painterResource(id = R.drawable.profile_placeholder) // Fallback to placeholder
                    },
                    contentDescription = "Profile Image",
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(Color.Gray)
                        .clickable {
                            // Launch image picker on click
                            // imagePickerLauncher.launch("image/*")
                        },
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(16.dp))

                // Profile Name and Status
                Column {
                    Text(
                        text = userProfile?.name ?: "Loading...",
                        style = MaterialTheme.typography.titleMedium,
                        fontSize = 18.sp
                    )
                    Text(
                        text =  userProfile?.status ?: "Loading...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }
            }
            HorizontalDivider(color = Color.Gray)

            // Settings Options Section
            SettingsOption("Account", "Manage your account settings", R.drawable.outline_key_24) {
                // Navigate to Account Settings screen
                navHostController.navigate(Routes.AccountScreen)
            }
            SettingsOption("Chats", "Customize your chat settings", R.drawable.outline_chat_24) {
                // Navigate to Chats settings screen
                navHostController.navigate(Routes.ChatsSetting)
            }
            SettingsOption(
                "Notifications",
                "Manage your notification preferences",
                R.drawable.baseline_notifications_none_24
            ) {
                // Navigate to Notifications settings screen
                navHostController.navigate(Routes.NotificationsScreen)
            }
            SettingsOption(
                "Storage and Data",
                "Manage storage and data usage",
                R.drawable.baseline_data_usage_24
            ) {
                // Navigate to Storage settings screen
                navHostController.navigate(Routes.StorageAndDataScreen)
            }
            SettingsOption("Help", "Get help and support", R.drawable.baseline_help_outline_24) {
                // Navigate to Help screen
                navHostController.navigate(Routes.HelpScreen)
            }
            SettingsOption(
                "Invite Friends",
                "Invite your friends to WhatsApp",
                R.drawable.outline_people_24
            ) {
                // Navigate to Invite Friends screen
                navHostController.navigate(Routes.InviteFriendsScreen)
            }

            // Dark Mode Toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Dark Mode", fontSize = 16.sp)
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = darkModeEnabled,
                    onCheckedChange = { darkModeEnabled = it },
                    colors = SwitchDefaults.colors(
                        checkedTrackColor = colorResource(id = R.color.light_green)
                    )
                )
            }

            // Log Out Section
            TextButton(onClick = { /* Handle Logout */ }) {
                Text(
                    text = "Log Out",
                    color = Color.Red,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun SettingsOption(title: String,description: String, icon: Int, onClick: () -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(34.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = title, fontSize = 16.sp)
                // Subtext description
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray,
                fontSize = 16.sp
            )
        }
    }
}

