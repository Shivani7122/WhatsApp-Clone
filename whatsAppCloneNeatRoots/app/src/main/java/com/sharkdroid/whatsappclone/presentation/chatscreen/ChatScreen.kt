package com.sharkdroid.whatsappclone.presentation.chatscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.rememberImagePainter
import com.google.firebase.auth.FirebaseAuth
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.models.ChatListModel
import com.sharkdroid.whatsappclone.models.Message
import com.sharkdroid.whatsappclone.presentation.chat_box.ChatListBox
import com.sharkdroid.whatsappclone.viewmodels.HomeViewModel

@Composable
fun ChatScreen(
    navController: NavHostController,
    phoneNumber: String, // Phone number of the user whose chat is opened
    homeViewModel: HomeViewModel // ViewModel instance
) {
    val chatList = remember { mutableStateListOf<ChatListModel>() }

    LaunchedEffect(Unit) {
        homeViewModel.loadChatList(currentUserPhoneNumber = "") {
            chatList.clear()
            chatList.addAll(it)
        }
    }

    var userName by remember { mutableStateOf("") }
    var senderPhoneNumber by remember { mutableStateOf("") } // Store the sender's phone number
    val messages = remember { mutableStateListOf<Message>() }
    var messageText by remember { mutableStateOf("") }
    var isEmojiOpen by remember { mutableStateOf(false) }
    var profileImageBase64 by remember { mutableStateOf("") }
    val bitmap = profileImageBase64?.let { homeViewModel.base64ToBitmap(it) }

    // Fetch user details when the screen is loaded
    LaunchedEffect(phoneNumber) {
        homeViewModel.searchUserByPhoneNumber(phoneNumber) { user ->
            if (user != null) {
                userName = user.name.toString()// Assuming `ChatListModel` has a `name` field
                profileImageBase64 =
                    user.profileImage.toString() // Assuming profileImage is stored as base64
            } else {
                userName = "Unknown User"
            }
        }
    }

    // Fetch the current user's phone number (sender)
    LaunchedEffect(Unit) {
        senderPhoneNumber = FirebaseAuth.getInstance().currentUser?.phoneNumber ?: ""
    }

    // Listen for new messages using getMessages
    LaunchedEffect(phoneNumber) {
        homeViewModel.getMessages(senderPhoneNumber, phoneNumber) { newMessage ->
            messages.add(newMessage) // Add the new message to the list
        }
    }

    Scaffold(
        topBar = {
            Column {

                Box(Modifier.fillMaxWidth().background(Color.White)) {
                    // Contact Image & Name with 3 dots icon
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 2.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                                contentDescription = "Options",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        // Contact's Image (Avatar)

                        Image(
                            painter = if (bitmap != null) {
                                rememberImagePainter(bitmap) // Use the decoded Bitmap
                            } else {
                                painterResource(id = R.drawable.profile_placeholder) // Fallback to placeholder
                            },
                            contentDescription = "Profile Image",
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.Gray),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        // Contact Name or Number
                        Text(
                            text = userName,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )

                        // Three Dots Icon for options
                        IconButton(onClick = { /* TODO: Options */ }) {
                            Icon(
                                painter = painterResource(id = R.drawable.more),
                                contentDescription = "Options",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
                HorizontalDivider()
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .background(Color.White)
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()
            ) {
                // Background Image
                Image(
                    painter = painterResource(id = R.drawable.whatsapp_chat_background),
                    contentDescription = "Chat Background",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Chat messages displayed in a LazyColumn
                LazyColumn(
                    modifier = Modifier
                        //.weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.Bottom
                ) {
                    items(messages) { message ->
                        MessageBubble(
                            message = message,
                            isSent = message.senderPhoneNumber == senderPhoneNumber
                        )
                    }
                }
            }

            // Text Input Field with additional options
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .background(Color.White)
            ) {
                // Emoji Button
                IconButton(
                    onClick = { isEmojiOpen = !isEmojiOpen },
                    modifier = Modifier.align(Alignment.CenterVertically)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.outline_emoji_emotions_24),
                        contentDescription = "Emoji",
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Text input field
                BasicTextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .background(
                            Color.Gray.copy(alpha = 0.1f),
                            shape = MaterialTheme.shapes.medium
                        )
                        .padding(12.dp),
                    singleLine = true
                )

                // File Attach Button
                IconButton(
                    onClick = { /* Handle file attach action */ },
                    modifier = Modifier.align(Alignment.CenterVertically)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_attach_file_24),
                        contentDescription = "Attach File",
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Camera Button
                IconButton(
                    onClick = { /* Handle camera action */ },
                    modifier = Modifier.align(Alignment.CenterVertically)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.camera), // Replace with your camera icon
                        contentDescription = "Camera",
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Recording or Send button outside the TextField
                if (messageText.isEmpty()) {
                    // If no text is entered, show Recording button
                    IconButton(
                        onClick = {  },
                        modifier = Modifier.align(Alignment.CenterVertically),
                        colors = IconButtonDefaults.iconButtonColors(colorResource(id = R.color.light_green))
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.baseline_mic_24),
                            contentDescription = "Start Recording",
                            modifier = Modifier.size(24.dp),
                            tint = Color.White
                        )
                    }
                } else {
                    // If text is entered, show Send button
                    IconButton(
                        onClick = {
                            /*if (messageText.isNotBlank()) {
                                // Add the entered text to the messages list
                                messages = messages + messageText
                                messageText = "" // Clear the text after sending
                            }*/
                            if (messageText.isNotBlank()) {
                                homeViewModel.sendMessage(senderPhoneNumber, phoneNumber, messageText)
                                messageText = "" // Clear the input after sending
                            }
                        },
                        modifier = Modifier.align(Alignment.CenterVertically),
                        colors = IconButtonDefaults.iconButtonColors(colorResource(id = R.color.light_green))
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.baseline_send_24),
                            contentDescription = "send",
                            modifier = Modifier.size(24.dp),
                            tint = Color.White
                        )
                    }
                }

            }
        }
    }
}



@Composable
fun MessageBubble(message: Message, isSent: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp),
        horizontalArrangement = if (isSent) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = if (isSent) Color(0xFFDCF8C6) else Color(0xFFFFFFFF),
                    shape = MaterialTheme.shapes.medium
                )
                .padding(12.dp)
        ) {
            Text(
                text = message.message,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = if (isSent) Color.Black else Color.DarkGray
                )
            )
        }
    }
}