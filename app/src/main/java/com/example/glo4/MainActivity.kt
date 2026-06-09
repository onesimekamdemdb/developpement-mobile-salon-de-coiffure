package com.example.glo4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.glo4.data.local.AppDatabase
import com.example.glo4.data.local.SalonEntity
import com.example.glo4.navigation.AppNavigation
import com.example.glo4.ui.theme.GLO4Theme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val database = AppDatabase.getDatabase(applicationContext)

                val testSalon = SalonEntity(
                    name = "Salon Prestige",
                    address = "Rue de l'ENSPM, Maroua",
                    rating = 4.8,
                    imageUrl = ""
                )

                database.salonDao().insertSalons(listOf(testSalon))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        setContent {
            GLO4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}