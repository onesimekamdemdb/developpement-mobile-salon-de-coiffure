package com.example.glo4.models

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.glo4.data.local.AppDatabase
import com.example.glo4.data.local.SalonEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class SalonViewModel(context: Context) : ViewModel() {
    private val salonDao = AppDatabase.getDatabase(context).salonDao()

    private val _salons = MutableStateFlow<List<SalonEntity>>(emptyList())
    val salons: StateFlow<List<SalonEntity>> = _salons

    init {
        viewModelScope.launch {
            // Le .catch évite que l'application ne se ferme si la lecture SQL échoue au démarrage
            salonDao.getAllSalons()
                .catch { emit(emptyList()) }
                .collect { liste ->
                    _salons.value = liste
                }
        }
    }
}