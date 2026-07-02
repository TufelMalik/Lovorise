package com.techquantum.lovoriseapp.module.discoverFeed.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.techquantum.lovoriseapp.module.discoverFeed.ui.DiscoverFeedScreen
import com.techquantum.lovoriseapp.module.discoverFeed.ui.SearchScreen
import com.techquantum.lovoriseapp.module.discoverFeed.ui.StoryViewerScreen

fun NavGraphBuilder.homeGraph(navController: NavHostController) {

    composable<HomeRoute.DiscoverFeed> {
        DiscoverFeedScreen(
            onSearchClick = {
                navController.navigate(HomeRoute.Search)
            },
            onStoryClick = { storyId ->
                navController.navigate(HomeRoute.StoriesScreen(storyId = storyId))
            }
        )
    }

    composable<HomeRoute.Search> {
        SearchScreen(onBackClick = { navController.popBackStack() })
    }

    composable<HomeRoute.StoriesScreen> { backStackEntry ->
        val storyRoute = backStackEntry.toRoute<HomeRoute.StoriesScreen>()

         StoryViewerScreen(
             storyId = storyRoute.storyId,
             onClose = { navController.popBackStack() }
         )
    }
}