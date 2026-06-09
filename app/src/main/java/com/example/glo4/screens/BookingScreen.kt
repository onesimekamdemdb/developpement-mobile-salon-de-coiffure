package com.example.glo4.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.glo4.models.Salon

val daysList = listOf("Lun 08", "Mar 09", "Mer 10", "Jeu 11", "Ven 12", "Sam 13")
val hoursList = listOf("09:00", "10:00", "11:00", "13:30", "14:30", "15:30", "16:30", "17:30")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    salon: Salon,
    serviceName: String,
    price: String,
    onBackClick: () -> Unit,
    onBookingConfirmed: () -> Unit
) {
    var selectedDay by remember { mutableStateOf("") }
    var selectedHour by remember { mutableStateOf("") }

    // États pour le flux de paiement
    var showPaymentBottomSheet by remember { mutableStateOf(false) }
    var selectedPaymentMethod by remember { mutableStateOf("Sur place") }
    var phoneNumber by remember { mutableStateOf("") }
    var showSuccessDialog by remember { mutableStateOf(false) }

    // Code Marchand fictif pour la démo de ton application
    val merchantCode = "654321"

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prendre RDV", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.Default.ArrowBack, null) } }
            )
        },
        bottomBar = {
            Button(
                onClick = { showPaymentBottomSheet = true }, // On ouvre la feuille de paiement d'abord
                enabled = selectedDay.isNotEmpty() && selectedHour.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().padding(16.dp).height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24))
            ) { Text("Choisir le mode de paiement", color = Color.White, fontWeight = FontWeight.Bold) }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 24.dp)) {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E24)), shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Prestation sélectionnée", color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp)
                    Text(serviceName, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Prix : $price", color = Color(0xFFC5A880), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(text = "Choisir une date", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                daysList.forEach { day ->
                    val isSelected = selectedDay == day
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(if (isSelected) Color(0xFFC5A880) else Color.White, RoundedCornerShape(14.dp))
                            .border(1.dp, if (isSelected) Color(0xFFC5A880) else Color(0xFFE5E5EA), RoundedCornerShape(14.dp))
                            .clickable { selectedDay = day }
                            .padding(vertical = 14.dp),
                        contentAlignment = Alignment.Center
                    ) { Text(text = day, color = if (isSelected) Color.White else Color(0xFF1E1E24), fontWeight = FontWeight.SemiBold, fontSize = 12.sp) }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(text = "Horaires disponibles", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            LazyVerticalGrid(columns = GridCells.Fixed(3), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(hoursList) { hour ->
                    val isSelected = selectedHour == hour
                    Box(
                        modifier = Modifier
                            .background(if (isSelected) Color(0xFF1E1E24) else Color.White, RoundedCornerShape(12.dp))
                            .border(1.dp, if (isSelected) Color(0xFF1E1E24) else Color(0xFFE5E5EA), RoundedCornerShape(12.dp))
                            .clickable { selectedHour = hour }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) { Text(text = hour, color = if (isSelected) Color.White else Color(0xFF1E1E24), fontWeight = FontWeight.Medium) }
                }
            }
        }
    }

    // --- BOTTOM SHEET POUR LE CHOIX ET LE CALCUL DU MODE DE PAIEMENT ---
    if (showPaymentBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showPaymentBottomSheet = false },
            containerColor = Color.White,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("Finaliser le paiement", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1E1E24))
                    Text("Sélectionnez votre moyen de règlement préféré.", color = Color.Gray, fontSize = 13.sp)
                }

                // Liste des modes de paiement
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        listOf("Orange Money", "MTN Mobile Money", "Sur place").forEach { method ->
                            val isSelected = selectedPaymentMethod == method
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (isSelected) Color(0xFFC5A880).copy(alpha = 0.08f) else Color(0xFFF6F6FA), RoundedCornerShape(14.dp))
                                    .border(BorderStroke(if (isSelected) 2.dp else 0.dp, if (isSelected) Color(0xFFC5A880) else Color.Transparent), RoundedCornerShape(14.dp))
                                    .clickable { selectedPaymentMethod = method }
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(method, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = Color(0xFF1E1E24))
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { selectedPaymentMethod = method },
                                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFC5A880))
                                )
                            }
                        }
                    }
                }

                // encadré d'instructions USSD d'Afrique centrale en cas de paiement Mobile Money
                item {
                    AnimatedVisibility(visible = selectedPaymentMethod == "Orange Money" || selectedPaymentMethod == "MTN Mobile Money") {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E24)),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {
                                Text("Instruction de paiement mobile", color = Color(0xFFC5A880), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Spacer(modifier = Modifier.height(10.dp))

                                OutlinedTextField(
                                    value = phoneNumber,
                                    onValueChange = { phoneNumber = it },
                                    label = { Text("Numéro de téléphone") },
                                    placeholder = { Text("Ex: 6xxxxxxx") },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(10.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFFC5A880),
                                        unfocusedBorderColor = Color(0xFFE5E5EA),
                                        focusedContainerColor = Color.White,
                                        unfocusedContainerColor = Color.White
                                    )
                                )

                                Spacer(modifier = Modifier.height(14.dp))
                                Text("Code USSD à composer pour valider :", color = Color.White, fontSize = 12.sp)

                                // Extraction du montant numérique de ta String price (ex: "45 €" ou "4500 F" -> "45" ou "4500")
                                val numericPrice = price.replace(Regex("[^0-9]"), "")

                                // Construction dynamique de la syntaxe USSD camerounaise standard
                                val ussdCode = if (selectedPaymentMethod == "Orange Money") {
                                    "#150*14*$merchantCode*$numericPrice#"
                                } else {
                                    "*126*1*1*$merchantCode*$numericPrice#"
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = ussdCode, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f))
                                    IconButton(onClick = { /* Optionnel: Ajouter un Toast de copie */ }) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copier", tint = Color(0xFFC5A880), modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                // Bouton Final de confirmation de la réservation
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            showPaymentBottomSheet = false
                            showSuccessDialog = true
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Confirmer et bloquer le créneau", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }
            }
        }
    }

    // --- DIALOGUE ALERTE DE SUCCÈS ---
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            icon = { Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF4CAF50), modifier = Modifier.size(44.dp)) },
            title = { Text("Réservation Enregistrée !", fontWeight = FontWeight.Bold) },
            text = {
                Text(
                    if (selectedPaymentMethod == "Sur place") {
                        "Votre demande pour le $selectedDay à $selectedHour a été validée. Vous réglerez la somme de $price directement au salon."
                    } else {
                        "Votre réservation est bloquée ! Veuillez composer le code USSD indiqué pour effectuer le dépôt et garantir votre place."
                    }
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        // Injection instantanée dans la liste d'onglets globaux du profil
                        globalAppointmentsList.add(
                            ProfileAppointmentModel(salon, selectedDay, selectedHour, serviceName, price)
                        )
                        onBookingConfirmed()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E1E24))
                ) { Text("Super, merci !") }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(20.dp)
        )
    }
}