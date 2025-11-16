package com.ndroid.p2.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ndroid.p2.screens.LoginScreen
import com.ndroid.p2.screens.ProductHomeScreen
import javax.inject.Inject


/**
 * Created by Nityen on 30-10-2025.
 */

@Composable
fun AppNavigation(modifier: Modifier = Modifier, sharePreferenceManger: SharePreferenceManger) {
    val controller = rememberNavController()

    val hasLoggedIn = sharePreferenceManger.hasValidTokens()
    val routeTo = if(hasLoggedIn) AppScreens.HomeScreen.route else AppScreens.LoginScreen.route


    NavHost(controller, startDestination = routeTo) {
        composable(AppScreens.LoginScreen.route) {
            LoginScreen( onNavigateToPlayList = {
                controller.navigate(AppScreens.HomeScreen.route){
                    popUpTo(AppScreens.LoginScreen.route){ inclusive = true}
                }
            }, sharePreferenceManger = sharePreferenceManger)
        }

        composable(AppScreens.HomeScreen.route) {
            ProductHomeScreen(sharePreferenceManger, controller
               )
//            PlayListScreen(onLogoutClick = {
//                sharePreferenceManger.clearAuthData()
//                controller.navigate(AppScreens.LoginScreen.route)
//            }, sharePreferenceManger)
        }
    }
}