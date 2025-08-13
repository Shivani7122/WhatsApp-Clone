package com.sharkdroid.whatsappclone.navigation

import kotlinx.serialization.Serializable

sealed class Routes {


    @Serializable
    data object HomeScreen:Routes()

    @Serializable
    data object UpdateScreen:Routes()

    @Serializable
    data object CommunitiesScreen:Routes()

    @Serializable
    data object CallsScreen:Routes()

    @Serializable
    data object WelComeScreen:Routes()

    @Serializable
    data object AuthScreen:Routes()

    @Serializable
    data object LoginScreen:Routes()

    @Serializable
    data object SettingsScreen:Routes()

    @Serializable
    data object AccountScreen:Routes()

    @Serializable
    data object ChatsSetting:Routes()

    @Serializable
    data object HelpScreen:Routes()

    @Serializable
    data object InviteFriendsScreen:Routes()

    @Serializable
    data object NotificationsScreen:Routes()

    @Serializable
    data object StorageAndDataScreen:Routes()

    @Serializable
    data object ChatScreen : Routes() {
        const val route = "chat_screen/{phoneNumber}"
        fun createRoute(phoneNumber: String) = "chat_screen/$phoneNumber"
    }

    @Serializable
    data object ProfileScreen:Routes()

    @Serializable
    data object UserProfileScreen:Routes()


    @Serializable
    data object SplashScreen:Routes()

}


