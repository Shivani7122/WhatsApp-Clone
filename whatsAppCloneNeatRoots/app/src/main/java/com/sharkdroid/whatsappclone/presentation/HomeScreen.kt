package com.sharkdroid.whatsappclone.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.presentation.bottomnavigationn.BottomNavigationn
import com.sharkdroid.whatsappclone.presentation.chat_box.ChatListBox
import com.sharkdroid.whatsappclone.models.ChatListModel
import com.sharkdroid.whatsappclone.viewmodels.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navHostController: NavHostController,viewModel: HomeViewModel = hiltViewModel()) {


    var showPopup by remember { mutableStateOf(false) }
    //var chatData by remember { mutableStateOf(listOf<ChatListModel>()) }

    // Observe the chat list from the ViewModel
    val chatData by viewModel.chatList.collectAsState()

    val userId = FirebaseAuth.getInstance().currentUser?.uid

    // Use LaunchedEffect to load the user's chats when the screen is launched
    if (userId != null) {
        LaunchedEffect(userId) {
            viewModel.getChatsForUser(userId) { chats ->
                // You can handle the chats here if you need to update other UI elements
            }
        }
    }

    var showMenu by remember { mutableStateOf(false) }

    Scaffold (
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showPopup = true },
                containerColor = colorResource(id = R.color.light_green),
                contentColor = Color.White,
                modifier = Modifier
                    .size(65.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.add_chat_icon),
                    contentDescription = "Add Call",
                    modifier = Modifier.size(28.dp),
                    tint = Color.White
                )
            }
        },
        bottomBar = {

            BottomNavigationn(navHostController, selectedItem = 0, onClick = { index ->
                when (index) {
                    0 -> { navHostController.navigate(Routes.HomeScreen); }
                    1 -> navHostController.navigate(Routes.UpdateScreen)
                    2 -> navHostController.navigate(Routes.CommunitiesScreen)
                    3 -> navHostController.navigate(Routes.CallsScreen)
                }
            })
        }
        ){

        Column(modifier = Modifier
            .padding(it)
            .background(Color.White)) {

            Spacer(modifier = Modifier.height(8.dp))

            Box(Modifier.fillMaxWidth()) {
                var isSearching by remember { mutableStateOf(false) }
                var searchText by remember { mutableStateOf("") }
                var showMenu by remember { mutableStateOf(false) }

                // Conditional Title or Search Field
                if (isSearching) {
                    TextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        placeholder = { Text("Search", color = Color.Gray) },
                        singleLine = true,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 12.dp)
                            .fillMaxWidth(0.8f), // Adjust width of the search field
                        colors = TextFieldDefaults.textFieldColors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            containerColor = Color.Transparent
                        )
                    )
                } else {
                    Text(
                        text = "WhatsApp",
                        fontSize = 28.sp,
                        color = colorResource(id = R.color.light_green),
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 12.dp),
                        fontWeight = FontWeight.Bold
                    )
                }

                // Icons
                Row(modifier = Modifier.align(Alignment.CenterEnd)) {
                    IconButton(onClick = { /* Handle Camera Action */ }) {
                        Icon(
                            painter = painterResource(id = R.drawable.camera),
                            contentDescription = null,
                            Modifier.size(24.dp)
                        )
                    }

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
                        IconButton(onClick = { isSearching = true }) {
                            Icon(
                                painter = painterResource(id = R.drawable.search),
                                contentDescription = null,
                                Modifier.size(24.dp)
                            )
                        }
                    }

                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(
                            painter = painterResource(id = R.drawable.more),
                            contentDescription = null,
                            Modifier.size(24.dp)
                        )
                        DropdownMenu(
                            expanded = showMenu,
                            onDismissRequest = { showMenu = false },
                            modifier = Modifier.background(Color.White)
                        ) {
                            DropdownMenuItem(
                                text = { Text("New Group") },
                                onClick = {
                                    // Handle New Group action
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("New Broadcast") },
                                onClick = {
                                    // Handle New Broadcast action
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Linked Devices") },
                                onClick = {
                                    // Handle Linked Devices action
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Starred Messages") },
                                onClick = {
                                    // Handle Starred Messages action
                                    showMenu = false
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Settings") },
                                onClick = {
                                    // Handle Settings action
                                    showMenu = false
                                    navHostController.navigate(Routes.SettingsScreen)
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))


            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            // Show the Popup for adding a user
            if (showPopup) {
                AddUserPopup(
                    onDismiss = { showPopup = false },
                    onUserAdded = { newUser ->
                        //chatData = chatData + newUser // Add the new user to chat data
                        viewModel.addChat(newUser) // Add the new user to the chat list
                    }
                )
            }

            LazyColumn {
                items(chatData) { chat ->
                    ChatListBox(
                        chatListModel = chat,
                        onClick = {
                            navHostController.navigate(Routes.ChatScreen.createRoute(phoneNumber = chat.phoneNumber?: "ok"))
                        },
                        HomeViewModel()
                    )
                }
            }


        }

    }
}

@Composable
fun AddUserPopup(
    onDismiss: () -> Unit,
    onUserAdded: (ChatListModel) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    var phoneNumber by remember { mutableStateOf("") }
    var userFound by remember { mutableStateOf<ChatListModel?>(null) }
    var isSearching by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        TextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Enter Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                focusedIndicatorColor = colorResource(id = R.color.light_green)

            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(
                onClick = {
                    isSearching = true
                    viewModel.searchUserByPhoneNumber(phoneNumber) { user ->
                        isSearching = false
                        if (user != null) {
                            userFound = user
                        } else {
                            userFound = null
                        }
                    }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(colorResource(id = R.color.light_green))
            ) {
                Text("Search")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = onDismiss,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(colorResource(id = R.color.light_green))
            ) {
                Text("Cancel")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isSearching) {
            Text("Searching...", color = Color.Gray)
        }

        userFound?.let {
            Column {
                Text("User Found: ${it.name}")
                Button(onClick = {
                    onUserAdded(it)
                    onDismiss()
                },
                    colors = ButtonDefaults.buttonColors(colorResource(id = R.color.light_green))
                ) {
                    Text("Add to Chat")
                }
            }
        } ?: run {
            if (!isSearching) {
                Text("No user found with this phone number", color = Color.Gray)
            }
        }
    }
}
