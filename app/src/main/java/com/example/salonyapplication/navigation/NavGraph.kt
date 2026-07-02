package com.example.salonyapplication.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.salonyapplication.ui.screens.*
import com.example.salonyapplication.viewmodel.SalonViewModel

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val viewModel: SalonViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        // ---------------- SPLASH ----------------
        composable(Screen.Splash.route) {
            SplashScreen(navController)
        }

        // ---------------- WELCOME ----------------
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onLoginClick = { navController.navigate(Screen.Login.route) },
                onSignUpClick = { navController.navigate(Screen.Signup.route) }
            )
        }

        // ---------------- LOGIN ----------------
        composable(Screen.Login.route) {
            LoginScreen(
                onRegisterClick = { navController.navigate(Screen.Signup.route) },
                onLoginClick = { navController.navigate(Screen.Location.route) }
            )
        }

        // ---------------- SIGNUP ----------------
        composable(Screen.Signup.route) {
            SignUpScreen(
                onLoginClick = { navController.navigate(Screen.Login.route) },
                onSignUpClick = { navController.navigate(Screen.Location.route) }
            )
        }

        // ---------------- LOCATION ----------------
        composable(Screen.Location.route) {
            LocationScreen(
                onShowSalonsClick = {
                    navController.navigate(Screen.Home.route)
                }
            )
        }

        // ---------------- HOME ----------------
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onSalonClick = { salon ->
                    navController.navigate(Screen.Salon.createRoute(salon.id))
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToBookings = {
                    navController.navigate(Screen.Bookings.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }

        // ---------------- SALON ----------------
        composable(Screen.Salon.route) { backStackEntry ->

            val salonId =
                backStackEntry.arguments?.getString("salonId")?.toInt() ?: 1

            val salon = viewModel.salons.firstOrNull { it.id == salonId }

            if (salon == null) return@composable

            SalonScreen(
                salonId = salonId,
                onBackClick = { navController.popBackStack() },
                onServiceClick = { service ->
                    when (service) {
                        "Hair Style" -> navController.navigate(Screen.HairStyle.createRoute(salon.name))
                        "Spa" -> navController.navigate(Screen.Spa.createRoute(salon.name))
                        "Nails" -> navController.navigate(Screen.Nails.createRoute(salon.name))
                        "Makeup" -> navController.navigate(Screen.Makeup.createRoute(salon.name))                    }
                },
                isFavorite = salon.isFavorite,
                onFavoriteToggle = {
                    viewModel.toggleFavorite(salonId)
                }
            )
        }

        composable(Screen.HairStyle.route) { backStackEntry ->

            val salonName = backStackEntry.arguments?.getString("salonName") ?: ""

            HairScreen(
                navController = navController,
                salonName = salonName
            )
        }

        // ---------------- SPA ----------------
        composable(Screen.Spa.route) { backStackEntry ->

            val salonName = backStackEntry.arguments?.getString("salonName") ?: ""

            SpaScreen(
                navController = navController,
                salonName = salonName
            )
        }

        // ---------------- NAILS ----------------
        composable(Screen.Nails.route) { backStackEntry ->

            val salonName = backStackEntry.arguments?.getString("salonName") ?: ""

            NailsScreen(
                navController = navController,
                salonName = salonName
            )
        }

        // ---------------- MAKEUP ----------------
        composable(Screen.Makeup.route) { backStackEntry ->

            val salonName = backStackEntry.arguments?.getString("salonName") ?: ""

            MakeupScreen(
                navController = navController,
                salonName = salonName
            )
        }

        // ---------------- CART ----------------
        composable(Screen.Cart.route) { backStackEntry ->

            val salonName =
                backStackEntry.arguments?.getString("salonName") ?: ""

            CartScreen(
                navController = navController,
                salonName = salonName
            )
        }

        // ---------------- FAVORITES ----------------
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                navController = navController,
                viewModel = viewModel,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route)
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToBookings = {
                    navController.navigate(Screen.Bookings.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }

        // ---------------- BOOKINGS ----------------
        composable(Screen.Bookings.route) {
            BookingsScreen(
                navController = navController,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route)
                },
                onNavigateToFavorites = {
                    navController.navigate(Screen.Favorites.route)
                },
                onNavigateToBookings = {
                    navController.navigate(Screen.Bookings.route)
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }

        // ---------------- PROFILE ----------------
        composable(Screen.Profile.route) {
            ProfileScreen(
                navController = navController,
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToFavorites = { navController.navigate(Screen.Favorites.route) },
                onNavigateToBookings = { navController.navigate(Screen.Bookings.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
    }
}