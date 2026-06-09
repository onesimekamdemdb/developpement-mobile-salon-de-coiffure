package com.example.glo4.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.glo4.data.local.SessionManager
import com.example.glo4.models.Salon
import com.example.glo4.screens.*
import kotlinx.coroutines.launch

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // Initialisation de ton SessionManager existant
    val sessionManager = remember { SessionManager(context) }

    // Lecture des flux de ton DataStore
    val onboardingCompleted by sessionManager.isOnboardingCompleted.collectAsState(initial = null)
    val isLoggedIn by sessionManager.isLoggedIn.collectAsState(initial = null)

    val sampleSalon = remember {
        Salon(
            name = "Salon Prestige",
            address = "Rue de l'ENSPM, Maroua",
            rating = 4.8,
            reviewCount = 124,
            imageUrl = "https://images.unsplash.com/photo-1560066984-138dadb4c035?auto=format&fit=crop&q=80&w=300",
            category = "Coupe Homme"
        )
    }

    var transitServiceName by remember { mutableStateOf("") }
    var transitPrice by remember { mutableStateOf("") }

    // Écran d'attente pendant que le DataStore lit le cache au démarrage
    if (onboardingCompleted == null || isLoggedIn == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = Color(0xFFC5A880))
        }
    } else {
        // CALCUL DYNAMIQUE DE LA ROUTE AU DÉMARRAGE
        // Si le cache est vidé, les deux vaudront 'false' et l'application s'ouvrira sur l'Onboarding !
        val startRoute = when {
            !onboardingCompleted!! -> Screen.Onboarding.route
            !isLoggedIn!! -> Screen.Login.route
            else -> Screen.MainContainer.route
        }

        NavHost(
            navController = navController,
            startDestination = startRoute
        ) {
            // 1. Écran d'Onboarding
            composable(Screen.Onboarding.route) {
                OnboardingScreen(onFinish = {
                    coroutineScope.launch {
                        sessionManager.setOnboardingCompleted(true)
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Onboarding.route) { inclusive = true }
                        }
                    }
                })
            }

            // 2. Écran de Connexion
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        coroutineScope.launch {
                            sessionManager.setLoggedIn(true, "token_de_test_valide")
                            navController.navigate(Screen.MainContainer.route) {
                                popUpTo(Screen.Login.route) { inclusive = true }
                            }
                        }
                    },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) }
                )
            }

            // 3. Écran d'Inscription
            composable(Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Register.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.popBackStack() }
                )
            }

            // 4. Le conteneur principal (Accueil + Profil)
            composable(Screen.MainContainer.route) {
                MainContainerScreen(
                    navController = navController,
                    onNavigateToDetail = {
                        try { navController.navigate(Screen.SalonDetail.route) } catch(e: Exception) {}
                    },
                    onLogoutClick = {
                        // CORRECTION DÉCONNEXION : Vide la session et renvoie vers l'écran de Login
                        coroutineScope.launch {
                            sessionManager.clearSession()
                            navController.navigate(Screen.Login.route) {
                                popUpTo(Screen.MainContainer.route) { inclusive = true }
                            }
                        }
                    }
                )
            }

            // 5. Détail du Salon
            composable(Screen.SalonDetail.route) {
                SalonDetailScreen(
                    salon = sampleSalon,
                    onBackClick = { navController.popBackStack() },
                    onBookAppointmentClick = { name, price ->
                        transitServiceName = name
                        transitPrice = price
                        try { navController.navigate(Screen.Booking.route) } catch(e: Exception) {}
                    }
                )
            }

            // 6. Écran de Réservation
            composable(Screen.Booking.route) {
                BookingScreen(
                    salon = sampleSalon,
                    serviceName = transitServiceName,
                    price = transitPrice,
                    onBackClick = { navController.popBackStack() },
                    onBookingConfirmed = {
                        try { navController.navigate(Screen.MainContainer.route) } catch(e: Exception) {}
                    }
                )
            }

            // 7. Écran de Discussion avec l'Agent
            composable("chat_agent_route") {
                ChatAgentScreen(onBackClick = { navController.popBackStack() })
            }
        }
    }
}