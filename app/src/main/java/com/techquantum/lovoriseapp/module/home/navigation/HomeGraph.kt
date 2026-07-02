package com.techquantum.lovoriseapp.module.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.techquantum.lovoriseapp.module.home.ui.HomeScreen

fun NavGraphBuilder.homeGraph() {
    composable<HomeRoute.HomeScreen> {
        HomeScreen()
    }
}