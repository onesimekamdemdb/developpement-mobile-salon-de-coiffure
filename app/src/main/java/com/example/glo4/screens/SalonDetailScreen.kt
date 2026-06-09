package com.example.glo4.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.glo4.models.Salon

data class Review(
    val clientName: String,
    val rating: Double,
    val date: String,
    val comment: String
)

val servicesList = listOf(
    Pair("Coupe Standard & Coiffage", "1500"),
    Pair("Coloration Complète", "2500 "),
    Pair("Soin Hydratant Intense", "8500 "),
    Pair("Tresses Africaines / Chignon", "5000")
)

val reviewsList = listOf(
    Review("Onésime Kamdem", 5.0, "Hier", "Excellent service ! Le coiffeur a parfaitement compris ce que je voulais. Je recommande vivement."),
    Review("Achille N.", 4.5, "Il y a 3 jours", "Salon très propre et accueil chaleureux. Prise de rendez-vous rapide et efficace.")
)

val salonGalleryPhotos = listOf(
    "https://images.unsplash.com/photo-1562322140-8baeececf3df?auto=format&fit=crop&q=80&w=300",
    "https://images.unsplash.com/photo-1605497746444-130750f188a6?auto=format&fit=crop&q=80&w=300",
    "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?auto=format&fit=crop&q=80&w=300"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SalonDetailScreen(
    salon: Salon,
    onBackClick: () -> Unit,
    onBookAppointmentClick: (serviceName: String, price: String) -> Unit
) {
    var selectedService by remember { mutableStateOf<Pair<String, String>?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Détails du Salon", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.Default.ArrowBack, null) } }
            )
        },
        bottomBar = {
            Box(modifier = Modifier.fillMaxWidth().background(Color.White).padding(16.dp)) {
                Button(
                    onClick = { selectedService?.let { onBookAppointmentClick(it.first, it.second) } },
                    enabled = selectedService != null,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(if(selectedService == null) "Sélectionnez un service" else "Réserver : ${selectedService?.first}", color = Color.White)
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            item {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    Text(text = "Galerie du salon", fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            AsyncImage(model = salon.imageUrl, contentDescription = null, modifier = Modifier.size(160.dp, 120.dp).clip(RoundedCornerShape(16.dp)), contentScale = ContentScale.Crop)
                        }
                        items(salonGalleryPhotos) { url ->
                            AsyncImage(model = url, contentDescription = null, modifier = Modifier.size(160.dp, 120.dp).clip(RoundedCornerShape(16.dp)), contentScale = ContentScale.Crop)
                        }
                    }
                }
            }

            item {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(text = salon.name, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E24))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = salon.address, fontSize = 14.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.background(Color(0xFFC5A880).copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Icon(Icons.Default.Star, null, tint = Color(0xFFC5A880), modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "${salon.rating} (${salon.reviewCount} avis)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E24))
                    }
                }
            }

            item {
                Text(text = "Prestations (Cliquez pour choisir)", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp))
            }

            items(servicesList) { service ->
                val isCurrentSelection = selectedService == service
                Card(
                    colors = CardDefaults.cardColors(containerColor = if (isCurrentSelection) Color(0xFFC5A880).copy(alpha = 0.15f) else Color.White),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 6.dp)
                        .clickable { selectedService = service },
                    border = if (isCurrentSelection) BorderStroke(1.5.dp, Color(0xFFC5A880)) else null
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(text = service.first, fontWeight = FontWeight.Medium)
                        Text(text = service.second, fontWeight = FontWeight.Bold, color = Color(0xFFC5A880))
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "Avis clients", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E24), modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
            }

            items(reviewsList) { review ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color(0xFFC5A880).copy(alpha = 0.2f)), contentAlignment = Alignment.Center) {
                                    Text(text = review.clientName.take(1), fontWeight = FontWeight.Bold, color = Color(0xFFC5A880))
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(text = review.clientName, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, null, tint = Color(0xFFC5A880), modifier = Modifier.size(14.dp))
                                Text(text = "${review.rating}", fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.padding(start = 2.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = review.comment, fontSize = 13.sp, color = Color.DarkGray, lineHeight = 18.sp)
                    }
                }
            }
        }
    }
}