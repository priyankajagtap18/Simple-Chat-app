package com.chatdemo.chat.navigation

import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.chatdemo.chat.ui.screen.ChatScreen
import com.chatdemo.chat.ui.screen.MenuListScreen


@Composable
fun ChatNavGraph() {
    val navController = rememberNavController()
    val onBackPress = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    NavHost(navController = navController, startDestination = MenuList) {

        composable<MenuList> {
            MenuListScreen(
                onMenuClick = { chat ->
                    navController.navigate(Chat(chat.id, chat.title))
                }
            )
        }

        composable<Chat> { backStackEntry ->
            val route = backStackEntry.toRoute<Chat>()
            ChatScreen(
                title = route.title,
                onNavigateUp = {
                    navController.popBackStack()
                },
            )
        }
    }
}
