package com.example.glo4.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.glo4.components.SalonCard
import com.example.glo4.models.Salon

val categoriesList = listOf("Tous", "Coupe Homme", "Coupe Femme", "Coloration", "Tresses / Chignons")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToAppointments: () -> Unit,
    onNavigateToAgent: () -> Unit,
    onNavigateToDetail: (Salon) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("Tous") }
    var searchQuery by remember { mutableStateOf("") }

    // FORCE DE SECOURS : Liste statique pour empêcher TOUT crash lié à la base de données Room
    val staticSalons = remember {
        listOf(
            Salon(
                name = "Salon Prestige",
                address = "Rue de l'ENSPM, Maroua",
                rating = 4.8,
                reviewCount = 124,
                imageUrl = "https://images.unsplash.com/photo-1560066984-138dadb4c035?auto=format&fit=crop&q=80&w=300",
                category = "Coupe Homme"
            ),
            Salon(
                name = "Elegant Touch",
                address = "Avenue Boukar Amadou, Maroua",
                rating = 4.5,
                reviewCount = 89,
                imageUrl = "https://images.unsplash.com/photo-1521590832167-7bcbfaa6381f?auto=format&fit=crop&q=80&w=300",
                category = "Coupe Femme"
            )
        )
    }

    // Application des filtres sur la liste statique sécurisée
    val filteredSalons = staticSalons.filter { salon ->
        val matchesCategory = selectedCategory == "Tous" || salon.category == selectedCategory
        val matchesSearch = salon.name.contains(searchQuery, ignoreCase = true) || salon.address.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color(0xFFFBFBFD)),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF1E1E24), RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                    .padding(24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("SalonMaroua", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { /* ... */ }) {
                                Icon(Icons.Default.Notifications, null, tint = Color.White)
                            }

                            Spacer(modifier = Modifier.width(4.dp))

                            // CORRECTION URGENTE : Remplacement de l'image de profil par l'icône d'avatar homme
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Profil",
                                modifier = Modifier.size(40.dp),
                                tint = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                    Text(text = "Trouvez votre style,", color = Color.White.copy(alpha = 0.7f), fontSize = 16.sp)
                    Text(text = "Onesime Kamdem ✨", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Rechercher un salon...", color = Color.Gray) },
                        leadingIcon = { Icon(Icons.Default.Search, null, tint = Color.Gray) },
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        )
                    )
                }
            }
        }

        item {
            Column(modifier = Modifier.padding(top = 24.dp, start = 24.dp, end = 24.dp)) {
                Text(text = "Catégories", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E24))
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(categoriesList) { category ->
                        val isSelected = category == selectedCategory
                        Box(
                            modifier = Modifier
                                .background(if (isSelected) Color(0xFFC5A880) else Color(0xFFE5E5EA).copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                                .clickable { selectedCategory = category }
                        ) {
                            Text(text = category, color = if (isSelected) Color.White else Color(0xFF1E1E24), fontSize = 14.sp)
                        }
                    }
                }
            }
        }

        item {
            Text(text = "Salons disponibles", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E24), modifier = Modifier.padding(top = 24.dp, start = 24.dp, end = 24.dp))
            Spacer(modifier = Modifier.height(16.dp))
        }

        items(filteredSalons) { salon ->
            Box(modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)) {
                SalonCard(salon = salon, onBookClick = { onNavigateToDetail(salon) })
            }
        }
    }
}