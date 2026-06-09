package com.example.glo4


sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object SalonDetail : Screen("salon_detail")
    object Booking : Screen("booking")
    object Profile : Screen("profile")
}