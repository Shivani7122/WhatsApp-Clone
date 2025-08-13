package com.sharkdroid.whatsappclone.presentation.callsscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.presentation.bottomnavigationn.BottomNavigationn

// Dummy data for calls
data class Call(val image: Int, val name: String, val time: String, val isMissed: Boolean)

val sampleCalls = listOf(
    Call(R.drawable.boy, "Salman Khan", "Yesterday, 8:30 PM", false),
    Call(R.drawable.boy1, "Shah Rukh Khan", "Today, 10:15 AM", true),
    Call(R.drawable.ashish_chanchlani, "Ashish Chanchlani", "Today, 2:00 PM", false),
    Call(R.drawable.hrithik_roshan, "Hrithik Roshan", "Nov, 8:30 PM", false),
    Call(R.drawable.akshay_kumar, "Akshay Kumar", "Oct, 10:15 AM", true),
    Call(R.drawable.boy3, "Amitabh Bachchan", "Mar, 2:00 PM", false)
)

// Dummy data for favorites
data class FavoriteContact(val image: Int, val name: String)

val sampleFavorites = listOf(
    FavoriteContact(R.drawable.mrbeast, "MrBeast"),
    FavoriteContact(R.drawable.bhuvan_bam, "Bhuvan Bam"),
    FavoriteContact(R.drawable.tripti_dimri, "Tripti Dimri"),
    FavoriteContact(R.drawable.akshay_kumar, "Akshay Kumar"),
    FavoriteContact(R.drawable.hrithik_roshan, "Hrithik Roshan"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CallsScreen(navHostController: NavHostController) {
    var showMenu by remember { mutableStateOf(false) }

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
                    var showMenu by remember { mutableStateOf(false) }

                    Row(
                        modifier = Modifier.align(Alignment.CenterStart),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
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
                                text = "Calls",
                                fontSize = 28.sp,
                                color = Color.Black,
                                modifier = Modifier
                                    .padding(start = 12.dp)
                            )
                        }

                        Spacer(modifier = Modifier.weight(1f))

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
                            IconButton(onClick = { isSearching = true}) {
                                Icon(
                                    painter = painterResource(id = R.drawable.search),
                                    contentDescription = "Search",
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
                                    text = { Text("Clear call log") },
                                    onClick = {
                                        // Handle Clear call log action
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
                HorizontalDivider()
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: Add new call action */ },
                containerColor = colorResource(id = R.color.light_green),
                contentColor = Color.White,
                modifier = Modifier
                    .size(65.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.add_call),
                    contentDescription = "Add Call",
                    modifier = Modifier.size(28.dp)
                )
            }
        },
        bottomBar = {

            BottomNavigationn(navHostController, selectedItem = 3, onClick = { index ->
                when (index) {
                    0 -> navHostController.navigate(Routes.HomeScreen)
                    1 -> navHostController.navigate(Routes.UpdateScreen)
                    2 -> navHostController.navigate(Routes.CommunitiesScreen)
                    3 -> {
                        navHostController.navigate(Routes.CallsScreen);
                    }
                }
            })
        }
    ) { it ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .background(Color.White)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Favorites Section
            FavoritesSection()

            Spacer(modifier = Modifier.height(16.dp))
            // Start new call button
            Button(
                onClick = { /* TODO: Navigate to new call screen */ },
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.light_green)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Start a new call",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Recent Calls Section
            Text(
                text = "Recent Calls",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyColumn {
                items(sampleCalls) { call ->
                    CallItem(call)
                }
            }
        }
    }
}

@Composable
fun CallItem(call: Call) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clickable { /* TODO: Navigate to call details */ },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Caller Image
        Image(
            painter = painterResource(id = call.image),
            contentDescription = "Caller Image",
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Call Info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = call.name,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Call status icon (missed or normal)
                Icon(
                    painter = painterResource(
                        id = if (call.isMissed) R.drawable.baseline_call_missed_24 else R.drawable.baseline_call_missed_24
                    ),
                    contentDescription = "Call Status",
                    tint = if (call.isMissed) Color.Red else colorResource(id = R.color.light_green),
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = call.time,
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            }
        }

        // Call Action Icon
        IconButton(onClick = { /* TODO: Make a call */ }) {
            Icon(
                painter = painterResource(id = R.drawable.telephone),
                contentDescription = "Call",
                tint = Color.Black,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
@Composable
fun FavoritesSection() {
    Column(modifier = Modifier.padding(start = 16.dp, bottom = 8.dp)) {
        Text(
            text = "Favorites",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
        ) {
            sampleFavorites.forEach { favorite ->
                FavoriteItem(favorite)
            }
        }
    }
}
@Composable
fun FavoriteItem(favorite: FavoriteContact) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(end = 12.dp)
    ) {
        Image(
            painter = painterResource(id = favorite.image),
            contentDescription = "Favorite Contact",
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = favorite.name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )
    }
}
