package com.example.glo4.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeTopBarMenu(
    onNavigateToAppointments: () -> Unit,
    onNavigateToAgent: () -> Unit
) {
    var isMenuExpanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { isMenuExpanded = true }) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menu Options",
                tint = Color.White // Reste blanc pour ton en-tête sombre
            )
        }

        DropdownMenu(
            expanded = isMenuExpanded,
            onDismissRequest = { isMenuExpanded = false },
            modifier = Modifier
                .background(Color.White, RoundedCornerShape(12.dp))
                .width(220.dp)
        ) {
            DropdownMenuItem(
                text = { Text("Prendre rendez-vous", fontWeight = FontWeight.Medium, fontSize = 14.sp) },
                leadingIcon = { Icon(Icons.Default.CalendarMonth, null, tint = Color(0xFFC5A880)) },
                onClick = {
                    isMenuExpanded = false
                    onNavigateToAppointments() // Appelle l'action passée en paramètre
                }
            )

            HorizontalDivider(color = Color(0xFFF1F1F4))

            DropdownMenuItem(
                text = { Text("Contacter un agent", fontWeight = FontWeight.Medium, fontSize = 14.sp) },
                leadingIcon = { Icon(Icons.Default.SupportAgent, null, tint = Color(0xFF1E1E24)) },
                onClick = {
                    isMenuExpanded = false
                    onNavigateToAgent() // Appelle l'action passée en paramètre
                }
            )
        }
    }
}