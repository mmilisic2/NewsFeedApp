package etf.ri.rma.newsfeedapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import etf.ri.rma.newsfeedapp.screen.FilterScreen
import etf.ri.rma.newsfeedapp.screen.NewsDetailsScreen
import etf.ri.rma.newsfeedapp.screen.NewsFeedScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val homeRoute = "/home"
    val filtersRoute = "/filters"
    val detailsRoute = "/details/{id}"

    NavHost(
        navController = navController,
        startDestination = homeRoute
    ) {
        composable(route = homeRoute) {
            NewsFeedScreen(navController = navController)
        }

        composable(route = filtersRoute) {
            FilterScreen(navController = navController)
        }
        composable(
            route = detailsRoute,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            if (id != null) {
                NewsDetailsScreen(newsId = id, navController = navController)
            }
        }
    }
}