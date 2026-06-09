package com.example.glo4.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object MainContainer : Screen("main_container")
    object SalonDetail : Screen("salon_detail")
    object Booking : Screen("booking")
}

enum class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    Home("home_tab", Icons.Default.Home, "Accueil"),
    Appointments("appointments_tab", Icons.Default.CalendarMonth, "Rendez-vous"),
    Profile("profile_tab", Icons.Default.Person, "Profil")
}