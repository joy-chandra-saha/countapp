package com.troneek.counterapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.troneek.counterapp.ui.screen.Homescreenui

@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
       startDestination = NavRoutes.Home
    ) {

        composable<NavRoutes.Home> {
            Homescreenui()
        }
    }

}


