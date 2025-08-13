package com.sharkdroid.whatsappclone.presentation.communitiesscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

// Dummy data for communities
data class Community(val image: Int, val name: String, val membersCount: String)

val sampleCommunities = listOf(
    Community(R.drawable.img, "Tech Enthusiasts", "256 members"),
    Community(R.drawable.img, "Photography Lovers", "128 members"),
    Community(R.drawable.img, "Travelers United", "512 members"),
    Community(R.drawable.img, "Tech Enthusiasts", "256 members"),
    Community(R.drawable.img, "Photography Lovers", "128 members"),
    Community(R.drawable.img, "Travelers United", "512 members"),
    Community(R.drawable.img, "Tech Enthusiasts", "256 members"),
    Community(R.drawable.img, "Photography Lovers", "128 members"),
    Community(R.drawable.img, "Travelers United", "512 members"),
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunitiesScreen(navHostController: NavHostController) {

    var showMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Box(Modifier.fillMaxWidth().background(Color.White)) {

                Column {

                    var isSearching by remember { mutableStateOf(false) }
                    var searchText by remember { mutableStateOf("") }
                    var showMenu by remember { mutableStateOf(false) }

                    Row(
                        modifier = Modifier.height(60.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (isSearching) {
                            TextField(
                                value = searchText,
                                onValueChange = { searchText = it },
                                placeholder = { Text("Search", color = Color.Gray) },
                                singleLine = true,
                                modifier = Modifier
                                    //.align(Alignment.CenterStart)
                                    .padding(start = 12.dp)
                                    .weight(1f),
                                    //.fillMaxWidth(0.8f), // Adjust width for the search field
                                colors = TextFieldDefaults.textFieldColors(
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    containerColor = Color.Transparent
                                )
                            )
                        } else {
                            Text(
                                text = "Communities",
                                fontSize = 28.sp,
                                color = Color.Black,
                                modifier = Modifier
                                    .padding(start = 12.dp)
                            )
                            Spacer(modifier = Modifier.weight(1f))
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
                                    contentDescription = "Search",
                                    Modifier.size(24.dp)
                                )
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
            }
        },
        bottomBar = {

            BottomNavigationn(navHostController, selectedItem = 2, onClick = { index ->
                when (index) {
                    0 -> navHostController.navigate(Routes.HomeScreen)
                    1 -> navHostController.navigate(Routes.UpdateScreen)
                    2 -> {
                        navHostController.navigate(Routes.CommunitiesScreen);
                    }
                    3 -> navHostController.navigate(Routes.CallsScreen)
                }
            })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Color.White)
        ) {
            // Start a new community button
            Button(
                onClick = { /* TODO: Navigate to create a new community */ },
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.light_green)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Start a new community",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Communities Section
            Text(
                text = "Your Communities",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            LazyColumn {
                items(sampleCommunities) { community ->
                    CommunityItem(community)
                }
            }
        }
    }
}

@Composable
fun CommunityItem(community: Community) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clickable { /* TODO: Open community details */ },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Community Image
        Image(
            painter = painterResource(id = community.image),
            contentDescription = "Community Image",
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Community Info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = community.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = community.membersCount,
                color = Color.Gray,
                fontSize = 14.sp
            )
        }
    }
}
