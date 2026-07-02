package com.example.salonyapplication.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Location : Screen("location")
    object Home : Screen("home")
    object Salon : Screen("salon/{salonId}") {
        fun createRoute(salonId: Int) = "salon/$salonId"
    }
    object Favorites : Screen("favorites")
    object Bookings : Screen("bookings")
    object Profile : Screen("profile")

    object HairStyle : Screen("hairStyle/{salonName}") {
        fun createRoute(name: String) = "hairStyle/$name"
    }
    object Spa : Screen("spa/{salonName}") {
        fun createRoute(name: String) = "spa/$name"
    }    object Nails : Screen("nails/{salonName}") {
        fun createRoute(name: String) = "nails/$name"
    }
    object Makeup : Screen("makeup/{salonName}") {
        fun createRoute(name: String) = "makeup/$name"
    }
    object Cart : Screen("cart/{salonName}") {
        fun createRoute(name: String) = "cart/$name"
    }
}