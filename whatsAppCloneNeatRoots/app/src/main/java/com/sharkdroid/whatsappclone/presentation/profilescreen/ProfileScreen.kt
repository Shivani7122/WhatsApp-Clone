package com.sharkdroid.whatsappclone.presentation.profilescreen

import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberImagePainter
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.presentation.settingsscreen.UserProfileViewModel
import com.sharkdroid.whatsappclone.viewmodels.PhoneAuthViewModel

@Composable
fun ProfileScreen(
    userProfileViewModel: UserProfileViewModel,
    phoneAuthViewModel: PhoneAuthViewModel,
    onMessageClick: () -> Unit,
    onCallClick: () -> Unit,
    onVideoCallClick: () -> Unit,
    navController: NavController
) {

    val userId = userProfileViewModel.userId

    LaunchedEffect(userId) {
        userProfileViewModel.fetchUserProfile(userId)
    }

    // Collect user profile data from ViewModel
    val userProfile = userProfileViewModel.userProfile.collectAsState().value

    // Initialize name and status as mutable states for user input
    val (name, setName) = remember { mutableStateOf(userProfile?.name ?: "") }
    val (status, setStatus) = remember { mutableStateOf(userProfile?.status ?: "") }

    val context = LocalContext.current as Activity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                contentDescription = "Options",
                modifier = Modifier.size(24.dp)
            )
        }
        // Profile Section
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
        ) {
            // Profile Image Picker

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
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
                    .clickable {
                        // Launch image picker on click
                        // imagePickerLauncher.launch("image/*")
                    },
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Editable Name
            TextField(
                value = userProfile?.name ?: "Loading...",
                onValueChange = setName,
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White
                ),
                textStyle = TextStyle(
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Editable Status
            TextField(
                value = userProfile?.status ?: "Loading...",
                onValueChange = setStatus,
                label = { Text("Status") },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White
                ),
                textStyle = TextStyle(
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Action Buttons (Message, Call, Video Call)
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.fillMaxWidth()
            ) {
                ActionButton(R.drawable.outline_chat_24, "Message", onMessageClick)
                ActionButton(R.drawable.telephone, "Call", onCallClick)
                ActionButton(R.drawable.camera, "Video Call", onVideoCallClick)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Phone Number Section
        SectionHeader("Phone Number")
        Text(
            text = userProfile?.phoneNumber ?: "Unknown",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(vertical = 8.dp)
        )
        Divider()

        Spacer(modifier = Modifier.height(16.dp))

        // Media, Links, and Groups Section
        SectionHeader("Media, Links, and Groups")
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White)
                .clickable { /* Navigate to Media & Links */ }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "View media, links, and documents",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Divider()

        Spacer(modifier = Modifier.height(16.dp))

        // Groups Section
        SectionHeader("Groups in Common")
        Text(
            text = "No groups in common",
            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray),
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Save Button to update the profile
        Button(
            onClick = {
                userProfileViewModel.updateUserProfile(name, status) // Function to update the profile in Firebase
            },
            colors = ButtonDefaults.buttonColors(colorResource(id = R.color.light_green)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Changes")
        }
        Spacer(modifier = Modifier.height(32.dp))


        Button(
            onClick = {
                phoneAuthViewModel.signOut(context)
                navController.navigate(Routes.WelComeScreen) {
                    // Ensure no back stack entry exists for the WelcomeScreen
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    launchSingleTop = true
                }
            },
            colors = ButtonDefaults.buttonColors(colorResource(id = R.color.light_green)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}

@Composable
fun ActionButton(icon: Int, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp)
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(color = colorResource(id = R.color.light_green)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(25.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall.copy(
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        ),
        modifier = Modifier.padding(vertical = 8.dp)
    )
}


