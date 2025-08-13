package com.sharkdroid.whatsappclone.presentation.updatescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sharkdroid.whatsappclone.R
import com.sharkdroid.whatsappclone.navigation.Routes
import com.sharkdroid.whatsappclone.presentation.bottomnavigationn.BottomNavigationn

@Composable
fun UpdateScreen(navHostController: NavHostController) {

    var showMenu by remember { mutableStateOf(false) }

    // Dummy data for preview
    val sampleStatuses = listOf(
        Status(R.drawable.kartik_aaryan, "Kartik Aaryan", "Just now"),
        Status(R.drawable.ashish_chanchlani, "Ashish Chanchlani", "10 minutes ago"),
        Status(R.drawable.carryminati, "Carryminati", "1 hour ago")
    )

    val sampleChannels = listOf(
        Channel(R.drawable.neat_roots, "Neat Roots", "Latest news in tech."),
        Channel(R.drawable.img, "Food Lovers", "Discover new recipes."),
        Channel(R.drawable.whatsapp_icon, "WhatsApp", "Explore the world!")
    )

    Scaffold (
        topBar = {
            TopBar(navHostController = navHostController)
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
                    painter = painterResource(id = R.drawable.baseline_photo_camera_24),
                    contentDescription = "Add Call",
                    modifier = Modifier.size(28.dp),
                    tint = Color.White
                )
            }
        },
        bottomBar = {

            BottomNavigationn(navHostController, selectedItem = 1, onClick = { index ->
                when (index) {
                    0 -> navHostController.navigate(Routes.HomeScreen)
                    1 -> {
                        navHostController.navigate(Routes.UpdateScreen);
                    }
                    2 -> navHostController.navigate(Routes.CommunitiesScreen)
                    3 -> navHostController.navigate(Routes.CallsScreen)
                }
            })
        }
    ){it ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .verticalScroll(rememberScrollState())
                .background(Color.White)
        ) {
            // Status Section
            Text(
                text = "Status",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )

            MyStatusItem()
            sampleStatuses.forEach { status ->
                StatusItem(status)
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color.Gray)

            // Channels Section
            Text(
                text = "Channels",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Column (
                modifier = Modifier.padding(horizontal = 16.dp)
            ){
                Text(text = "Stay updated on topics that matter to you. Find channels to follow below.")
                Spacer(modifier = Modifier.height(32.dp))
                Text(text = "Find channels to follow")
            }
            Spacer(modifier = Modifier.height(16.dp))

            sampleChannels.forEach { channel ->
                ChannelItem(channel)
            }
            Row (
                modifier = Modifier.padding(horizontal = 16.dp)
            ){
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { /*TODO*/ },
                    colors = ButtonDefaults.buttonColors(Color.Transparent),
                    modifier = Modifier.border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(32.dp))
                ) {
                    Text(text = "Explore more", color = colorResource(id = R.color.dark_green))
                }
            }
        }
    }
}



