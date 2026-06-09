package com.example.glo4.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.glo4.models.Salon

// 1. MODÈLE DE DONNÉES
data class ProfileAppointmentModel(
    val salon: Salon,
    val date: String,
    val hour: String,
    val serviceName: String,
    val price: String,
    var userRating: Int? = null,
    var userComment: String? = null
)

// 2. VARIABLES GLOBALES DE TEST
val globalAppointmentsList = mutableStateListOf<ProfileAppointmentModel>()

val globalHistoryList = mutableStateListOf(
    ProfileAppointmentModel(
        salon = Salon("Studio Gold & Beauty", "45 Avenue des Fleurs", 4.9, 89, "https://images.unsplash.com/photo-1521590832167-7bcbfaa6381f?auto=format&fit=crop&q=80&w=150", "Coloration"),
        date = "Lun 01 Juin",
        hour = "14:30",
        serviceName = "Soin Hydratant",
        price = "45 €",
        userRating = 5,
        userComment = "J'ai beaucoup apprécié l'accueil et le service rendu"
    ),
    ProfileAppointmentModel(
        salon = Salon("L'Atelier Capillaire", "12 Rue de la Paix, Paris", 4.8, 124, "https://images.unsplash.com/photo-1560066984-138dadb4c035?auto=format&fit=crop&q=80&w=150", "Coupe Homme"),
        date = "Sam 20 Mai",
        hour = "10:00",
        serviceName = "Coupe Classique",
        price = "25 €"
    )
)

// --- 3. ÉCRAN DE PROFIL ENRICHI ---
@Composable
fun ProfileScreen(onLogoutClick: () -> Unit) {
    var activeSection by remember { mutableStateOf("main") }

    // CORRECTION : Changement de ton nom et adresse e-mail par défaut
    var userName by remember { mutableStateOf("Onesime Kamdem") }
    var userEmail by remember { mutableStateOf("onesimekamdem233@gmail.com") }
    var userPhone by remember { mutableStateOf("+237 697115745") }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFBFBFD))) {
        when (activeSection) {
            "personal_info" -> PersonalInfoSection(
                name = userName, email = userEmail, phone = userPhone,
                onSave = { n, e, p -> userName = n; userEmail = e; userPhone = p; activeSection = "main" },
                onBack = { activeSection = "main" }
            )
            "security" -> SecuritySection(onBack = { activeSection = "main" })
            "payments" -> PaymentMethodsSection(onBack = { activeSection = "main" })
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(top = 24.dp, bottom = 24.dp)
                ) {
                    item {
                        Text(
                            text = "Mon Compte",
                            fontWeight = FontWeight.Bold,
                            fontSize = 32.sp,
                            color = Color(0xFF1E1E24),
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                        )
                    }

                    // Header Utilisateur
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(contentAlignment = Alignment.BottomEnd) {
                                // CORRECTION : Plus d'image de femme, uniquement l'icône d'homme stylisée en blanc sur fond sombre
                                Box(
                                    modifier = Modifier
                                        .size(100.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFF1E1E24)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AccountCircle,
                                        contentDescription = "Avatar Homme",
                                        modifier = Modifier.size(80.dp),
                                        tint = Color.White
                                    )
                                }
                                IconButton(
                                    onClick = { },
                                    modifier = Modifier.size(32.dp).background(Color(0xFFC5A880), CircleShape)
                                ) {
                                    Icon(Icons.Default.Edit, null, tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(userName, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(0xFF1E1E24))
                            Text(userEmail, color = Color.Gray, fontSize = 14.sp)
                        }
                    }

                    item {
                        Text(
                            "Paramètres de l'application",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                        )
                    }

                    item {
                        Card(
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(20.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column {
                                ProfileOptionItem(icon = Icons.Default.Person, title = "Informations personnelles", onClick = { activeSection = "personal_info" })
                                ProfileOptionItem(icon = Icons.Default.Lock, title = "Mot de passe & Sécurité", onClick = { activeSection = "security" })
                                ProfileOptionItem(icon = Icons.Default.CreditCard, title = "Modes de paiement", onClick = { activeSection = "payments" })
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            "Support & Légal",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.Gray,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
                        )
                    }

                    item {
                        Card(
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(20.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column {
                                ProfileOptionItem(icon = Icons.Default.HelpOutline, title = "Centre d'aide & FAQ", onClick = {})
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(28.dp))
                        Button(
                            onClick = onLogoutClick,
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEAEA), contentColor = Color.Red),
                            shape = RoundedCornerShape(14.dp),
                            elevation = null
                        ) {
                            Icon(Icons.Default.ExitToApp, null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Se déconnecter", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileOptionItem(icon: ImageVector, title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable { onClick() }.padding(horizontal = 20.dp, vertical = 15.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(36.dp).background(Color(0xFFF1F1F4), CircleShape), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Color(0xFF1E1E24), modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(title, fontWeight = FontWeight.Medium, fontSize = 14.sp, color = Color(0xFF1E1E24))
        }
        Icon(Icons.Default.ChevronRight, null, tint = Color.LightGray, modifier = Modifier.size(18.dp))
    }
}

// --- SOUS-ÉCRANS DE GESTION COMPLÈTEMENT IMPLÉMENTÉS ---

@Composable
fun PersonalInfoSection(name: String, email: String, phone: String, onSave: (String, String, String) -> Unit, onBack: () -> Unit) {
    var editName by remember { mutableStateOf(name) }
    var editEmail by remember { mutableStateOf(email) }
    var editPhone by remember { mutableStateOf(phone) }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Informations personnelles", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color(0xFF1E1E24))
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = editName, onValueChange = { editName = it }, label = { Text("Nom complet") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = editEmail, onValueChange = { editEmail = it }, label = { Text("Adresse Email") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = editPhone, onValueChange = { editPhone = it }, label = { Text("Numéro de téléphone") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))

        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = { onSave(editName, editEmail, editPhone) }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24))) {
            Text("Enregistrer les modifications")
        }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Annuler", color = Color.Gray)
        }
    }
}

@Composable
fun SecuritySection(onBack: () -> Unit) {
    var oldPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Mot de passe & Sécurité", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color(0xFF1E1E24))
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(value = oldPassword, onValueChange = { oldPassword = it }, label = { Text("Ancien mot de passe") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
        OutlinedTextField(value = newPassword, onValueChange = { newPassword = it }, label = { Text("Nouveau mot de passe") }, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))

        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = onBack, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24))) {
            Text("Mettre à jour le mot de passe")
        }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Retour")
        }
    }
}

@Composable
fun PaymentMethodsSection(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("Modes de paiement enregistrés", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color(0xFF1E1E24))
        Spacer(modifier = Modifier.height(20.dp))

        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F1F4))) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CreditCard, null, tint = Color(0xFFC5A880))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Orange Money (**** 45)", fontWeight = FontWeight.Medium)
            }
        }
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F1F4))) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CreditCard, null, tint = Color(0xFFC5A880))
                Spacer(modifier = Modifier.width(12.dp))
                Text("MTN Mobile Money (**** 89)", fontWeight = FontWeight.Medium)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Retour", color = Color(0xFF1E1E24), fontWeight = FontWeight.Bold)
        }
    }
}

// --- 4. L'ÉCRAN GESTION DES RENDEZ-VOUS REMONTÉ ET CORRIGÉ ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppointmentsTab() {
    var selectedSubTab by remember { mutableStateOf(0) }
    var showReviewDialog by remember { mutableStateOf(false) }
    var selectedAppointmentForReview by remember { mutableStateOf<ProfileAppointmentModel?>(null) }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFFBFBFD)).padding(top = 24.dp)) {
        Text(
            text = "Mes Rendez-vous",
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            color = Color(0xFF1E1E24),
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
        )

        TabRow(
            selectedTabIndex = selectedSubTab,
            containerColor = Color.Transparent,
            contentColor = Color(0xFFC5A880),
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    Modifier.tabIndicatorOffset(tabPositions[selectedSubTab]),
                    color = Color(0xFFC5A880)
                )
            }
        ) {
            Tab(selected = selectedSubTab == 0, onClick = { selectedSubTab = 0 }, text = { Text("À venir", fontWeight = FontWeight.SemiBold, fontSize = 14.sp) })
            Tab(selected = selectedSubTab == 1, onClick = { selectedSubTab = 1 }, text = { Text("Historique", fontWeight = FontWeight.SemiBold, fontSize = 14.sp) })
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedSubTab == 0) {
            if (globalAppointmentsList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.CalendarMonth, null, modifier = Modifier.size(64.dp), tint = Color.LightGray)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Aucun rendez-vous prévu", color = Color.Gray, fontWeight = FontWeight.Medium)
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(globalAppointmentsList) { app ->
                        AppointmentCardPremium(app = app)
                    }
                }
            }
        } else {
            if (globalHistoryList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Aucun historique disponible", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(globalHistoryList) { app ->
                        HistoryCardPremium(
                            app = app,
                            onLeaveReviewClick = {
                                selectedAppointmentForReview = app
                                showReviewDialog = true
                            }
                        )
                    }
                }
            }
        }
    }

    if (showReviewDialog && selectedAppointmentForReview != null) {
        ReviewDialog(
            appointment = selectedAppointmentForReview!!,
            onDismiss = { showReviewDialog = false },
            onReviewSubmitted = { rating, comment ->
                val index = globalHistoryList.indexOf(selectedAppointmentForReview)
                if (index != -1) {
                    globalHistoryList[index] = selectedAppointmentForReview!!.copy(
                        userRating = rating,
                        userComment = comment
                    )
                }
                showReviewDialog = false
            }
        )
    }
}

// --- 5. COMPOSABLE : CARTE RENDEZ-VOUS À VENIR ---
@Composable
fun AppointmentCardPremium(app: ProfileAppointmentModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    AsyncImage(
                        model = app.salon.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.size(50.dp).clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(app.salon.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF1E1E24), maxLines = 1)
                        Text(app.serviceName, color = Color.Gray, fontSize = 13.sp, maxLines = 1)
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .background(Color(0xFFC5A880).copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Confirmé", color = Color(0xFFC5A880), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFE5E5EA).copy(alpha = 0.6f))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Date et Heure", color = Color.Gray, fontSize = 11.sp)
                    Text("${app.date} à ${app.hour}", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = Color(0xFF1E1E24))
                }
                Text(app.price, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFFC5A880))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(
                    onClick = { globalAppointmentsList.remove(app) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.Red.copy(alpha = 0.3f))
                ) { Text("Annuler", fontSize = 12.sp) }

                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24))
                ) {
                    Icon(Icons.Default.LocationOn, null, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Itinéraire", fontSize = 12.sp)
                }
            }
        }
    }
}

// --- 6. COMPOSABLE : CARTE HISTORIQUE ---
@Composable
fun HistoryCardPremium(app: ProfileAppointmentModel, onLeaveReviewClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    AsyncImage(model = app.salon.imageUrl, contentDescription = null, modifier = Modifier.size(54.dp).clip(RoundedCornerShape(14.dp)), contentScale = ContentScale.Crop)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(app.salon.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF1E1E24))
                        Text("${app.serviceName} • ${app.date}", color = Color.Gray, fontSize = 13.sp)
                    }
                }

                Box(
                    modifier = Modifier
                        .background(Color(0xFFE5E5EA), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Terminé", color = Color.DarkGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            if (app.userRating != null) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp), color = Color(0xFFE5E5EA).copy(alpha = 0.4f))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        repeat(5) { index ->
                            Icon(
                                imageVector = if (index < app.userRating!!) Icons.Default.Star else Icons.Default.StarBorder,
                                contentDescription = null,
                                tint = Color(0xFFFFC107),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Votre avis", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color(0xFF1E1E24))
                    }
                    if (!app.userComment.isNullOrEmpty()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "\"${app.userComment}\"", color = Color.DarkGray, fontSize = 13.sp)
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onLeaveReviewClick,
                    modifier = Modifier.fillMaxWidth().height(40.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFC5A880)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFC5A880))
                ) {
                    Icon(Icons.Default.Star, null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Donner mon avis", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// --- 7. COMPOSABLE : POPUP DE NOTATION ---
@Composable
fun ReviewDialog(appointment: ProfileAppointmentModel, onDismiss: () -> Unit, onReviewSubmitted: (rating: Int, comment: String) -> Unit) {
    var rating by remember { mutableStateOf(5) }
    var comment by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Votre avis sur ${appointment.salon.name}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E1E24)) },
        text = {
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Quelle note attribuez-vous à votre prestation ?", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(bottom = 12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 16.dp)) {
                    repeat(5) { index ->
                        val starIndex = index + 1
                        Icon(
                            imageVector = if (starIndex <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = null,
                            tint = Color(0xFFFFC107),
                            modifier = Modifier.size(36.dp).clickable { rating = starIndex }
                        )
                    }
                }

                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    placeholder = { Text("Écrivez votre commentaire ici...", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFFC5A880), unfocusedBorderColor = Color(0xFFE5E5EA))
                )
            }
        },
        confirmButton = {
            Button(onClick = { onReviewSubmitted(rating, comment) }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24)), shape = RoundedCornerShape(10.dp)) {
                Text("Soumettre", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Annuler", color = Color.Gray) }
        },
        shape = RoundedCornerShape(20.dp),
        containerColor = Color.White
    )
}