package com.example.glo4.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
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

// Modèle de données pour un message
data class MessageModel(
    val text: String,
    val isFromUser: Boolean,
    val time: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatAgentScreen(onBackClick: () -> Unit) {
    var textMessage by remember { mutableStateOf("") }

    // Liste de messages d'exemple (MutableStateList pour simuler l'envoi en direct)
    val messages = remember {
        mutableStateListOf(
            MessageModel("Bonjour ! Je suis Onésime, votre conseiller dédié. Comment puis-je vous aider aujourd'hui ?", false, "10:14"),
            MessageModel("Bonjour, j'aimerais savoir si le salon Studio Gold accepte les paiements par virement ?", true, "10:15"),
            MessageModel("Absolument ! Ils acceptent Orange Money, MTN MoMo et le règlement sur place. Le paiement par virement bancaire direct est aussi possible sur demande.", false, "10:16")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Avatar de l'agent
                        AsyncImage(
                            model = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&q=80&w=100",
                            contentDescription = "Agent Avatar",
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color.LightGray),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Agent Support", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("En ligne", color = Color(0xFF4CAF50), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            // Zone d'écriture du message (style WhatsApp)
            Surface(
                modifier = Modifier.navigationBarsPadding().imePadding(),
                tonalElevation = 2.dp,
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = textMessage,
                        onValueChange = { textMessage = it },
                        placeholder = { Text("Écrivez votre message...", color = Color.Gray, fontSize = 14.sp) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(24.dp),
                        maxLines = 3,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFC5A880),
                            unfocusedBorderColor = Color(0xFFE5E5EA),
                            focusedContainerColor = Color(0xFFF6F6FA),
                            unfocusedContainerColor = Color(0xFFF6F6FA)
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))

                    // Bouton d'envoi rond
                    IconButton(
                        onClick = {
                            if (textMessage.trim().isNotEmpty()) {
                                messages.add(MessageModel(textMessage, true, "20:00"))
                                textMessage = "" // Vide le champ
                            }
                        },
                        modifier = Modifier
                            .size(46.dp)
                            .background(Color(0xFF1E1E24), CircleShape)
                    ) {
                        Icon(Icons.Default.Send, contentDescription = "Envoyer", tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    ) { paddingValues ->
        // Arrière-plan de la discussion
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFFBFBFD))
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            items(messages) { message ->
                MessageBubble(message = message)
            }
        }
    }
}

@Composable
fun MessageBubble(message: MessageModel) {
    val bubbleColor = if (message.isFromUser) Color(0xFF1E1E24) else Color(0xFFE5E5EA)
    val textColor = if (message.isFromUser) Color.White else Color(0xFF1E1E24)
    val alignment = if (message.isFromUser) Alignment.CenterEnd else Alignment.CenterStart
    val shape = if (message.isFromUser) {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp, bottomEnd = 0.dp)
    } else {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp)
    }

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Column(
            horizontalAlignment = if (message.isFromUser) Alignment.End else Alignment.Start,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Box(
                modifier = Modifier
                    .background(bubbleColor, shape)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(text = message.text, color = textColor, fontSize = 14.sp)
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = message.time, color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 4.dp))
        }
    }
}