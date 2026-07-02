package com.techquantum.lovoriseapp.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.techquantum.lovoriseapp.module.discoverFeed.navigation.HomeRoute
import com.techquantum.lovoriseapp.module.discoverFeed.navigation.homeGraph

@Composable
fun AppNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute.DiscoverFeed,
        modifier = Modifier.padding(
            top = paddingValues.calculateTopPadding(),
            bottom = 0.dp
        )
    ) {
        homeGraph(navController = navController)
    }
}