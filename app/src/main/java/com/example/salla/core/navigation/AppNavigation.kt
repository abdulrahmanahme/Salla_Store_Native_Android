package com.example.salla.core.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.salla.features.favorites.presentation.FavoritesScreen
import com.example.salla.features.home.presentation.HomeScreen
import com.example.salla.features.product_details.presentation.ProductDetailsScreen
import com.example.salla.features.search.presentation.SearchScreen

@Composable
fun AppNavigation(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME
    ) {

        composable(NavRoutes.HOME) {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(
                        NavRoutes.details(productId)
                    )
                },
                onSearchClick = {
                    navController.navigate(NavRoutes.SEARCH)
                },
                onFavoritesClick = {
                    navController.navigate(NavRoutes.FAVORITES)
                }
            )
        }

        composable(NavRoutes.SEARCH) {
            SearchScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onProductClick = { productId ->
                    navController.navigate(
                        NavRoutes.details(productId)
                    )
                }
            )
        }

        composable(NavRoutes.FAVORITES) {
            FavoritesScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onProductClick = { productId ->
                    navController.navigate(
                        NavRoutes.details(productId)
                    )
                }
            )
        }

        composable(
            route = NavRoutes.DETAILS,
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.IntType
                }
            )
        ) {
            ProductDetailsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}