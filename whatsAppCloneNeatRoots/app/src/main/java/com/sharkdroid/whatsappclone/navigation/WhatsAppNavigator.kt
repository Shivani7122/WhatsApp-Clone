package com.sharkdroid.whatsappclone.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sharkdroid.whatsappclone.presentation.AuthScreen
import com.sharkdroid.whatsappclone.presentation.HomeScreen
import com.sharkdroid.whatsappclone.presentation.profilescreen.UserProfileScreen
import com.sharkdroid.whatsappclone.presentation.WelcomeScreen
import com.sharkdroid.whatsappclone.presentation.callsscreen.CallsScreen
import com.sharkdroid.whatsappclone.presentation.chatscreen.ChatScreen
import com.sharkdroid.whatsappclone.presentation.communitiesscreen.CommunitiesScreen
import com.sharkdroid.whatsappclone.presentation.profilescreen.ProfileScreen
import com.sharkdroid.whatsappclone.presentation.settingsscreen.SettingsScreen
import com.sharkdroid.whatsappclone.presentation.settingsscreen.UserProfileViewModel
import com.sharkdroid.whatsappclone.presentation.settingsscreen.accountscreen.AccountScreen
import com.sharkdroid.whatsappclone.presentation.settingsscreen.chatssetting.ChatsSetting
import com.sharkdroid.whatsappclone.presentation.settingsscreen.helpscreen.HelpScreen
import com.sharkdroid.whatsappclone.presentation.settingsscreen.invitefriendsscreen.InviteFriendsScreen
import com.sharkdroid.whatsappclone.presentation.settingsscreen.notificationsscreen.NotificationsScreen
import com.sharkdroid.whatsappclone.presentation.settingsscreen.storageanddatascreen.StorageAndDataScreen
import com.sharkdroid.whatsappclone.presentation.splashscreen.SplashScreen
import com.sharkdroid.whatsappclone.presentation.updatescreen.UpdateScreen
import com.sharkdroid.whatsappclone.viewmodels.HomeViewModel
import com.sharkdroid.whatsappclone.viewmodels.PhoneAuthViewModel

@Composable
fun WhatsAppNavigator(
    startDestination:Routes
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Routes.SplashScreen> {
            val vm : PhoneAuthViewModel=hiltViewModel()
            SplashScreen(vm,navController)
        }

        composable<Routes.HomeScreen> {
            HomeScreen(navController)
        }

        composable<Routes.UpdateScreen> {
            UpdateScreen(navController)
        }

        composable<Routes.CommunitiesScreen> {
            CommunitiesScreen(navController)
        }

        composable<Routes.CallsScreen> {
            CallsScreen(navController)
        }

        composable<Routes.WelComeScreen> {
            WelcomeScreen(navController)
        }

        composable<Routes.AuthScreen> {
            val vm : PhoneAuthViewModel=hiltViewModel()
            AuthScreen(navController, vm)
        }

        composable<Routes.SettingsScreen> {
            SettingsScreen(navController, userProfileViewModel = hiltViewModel())
        }


        composable<Routes.AccountScreen> {
            AccountScreen(navController)
        }

        composable<Routes.ChatsSetting> {
            ChatsSetting(navController)
        }

        composable<Routes.HelpScreen> {
            HelpScreen(navController)
        }

        composable<Routes.InviteFriendsScreen> {
            InviteFriendsScreen(navController)
        }

        composable<Routes.NotificationsScreen> {
            NotificationsScreen(navController)
        }

        composable<Routes.StorageAndDataScreen> {
            StorageAndDataScreen(navController)
        }

        composable(
            route = Routes.ChatScreen.route,
            arguments = listOf(navArgument("phoneNumber") { type = NavType.StringType })
        ) { backStackEntry ->
            val phoneNumber = backStackEntry.arguments?.getString("phoneNumber") ?: ""
            ChatScreen(
                navController = navController,
                phoneNumber = phoneNumber,
                homeViewModel = HomeViewModel()
            )
        }

        composable<Routes.UserProfileScreen> {
            val vm : PhoneAuthViewModel=hiltViewModel()
            UserProfileScreen( vm, navController)
        }

        composable<Routes.ProfileScreen> {
            val vm : PhoneAuthViewModel=hiltViewModel()
            val vmm : UserProfileViewModel = hiltViewModel()
            ProfileScreen( vmm, onVideoCallClick = {}, onCallClick = {}, onMessageClick = {}, navController = navController, phoneAuthViewModel = vm)
        }


    }
}
