package com.example.glo4.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.glo4.navigation.BottomNavItem
import com.example.glo4.models.Salon
import com.example.glo4.data.local.SessionManager
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun MainContainerScreen(
    navController: NavController,
    onNavigateToDetail: (Salon) -> Unit,
    onLogoutClick: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(BottomNavItem.Home) }
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val sessionManager = remember { SessionManager(context) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                BottomNavItem.values().forEach { item ->
                    NavigationBarItem(
                        selected = selectedTab == item,
                        onClick = { selectedTab = item },
                        label = { Text(item.label) },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFC5A880),
                            selectedTextColor = Color(0xFFC5A880),
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor = Color(0xFFC5A880).copy(alpha = 0.1f)
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                BottomNavItem.Home -> HomeScreen(
                    onNavigateToAppointments = {
                        selectedTab = BottomNavItem.Appointments
                    },
                    onNavigateToAgent = {
                        navController.navigate("chat_agent_route")
                    },
                    onNavigateToDetail = onNavigateToDetail
                )
                BottomNavItem.Appointments -> MyAppointmentsTab()
                BottomNavItem.Profile -> ProfileScreen(
                    onLogoutClick = {
                        // EFFACER LES DONNEES DE SESSION AU LOGOUT BEFORE REDIRECT
                        coroutineScope.launch {
                            sessionManager.clearSession()
                            onLogoutClick()
                        }
                    }
                )
            }
        }
    }
}