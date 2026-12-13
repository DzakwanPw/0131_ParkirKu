package com.example.parkirku.viewmodel.provider

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.parkirku.ParkirKuApp
import com.example.parkirku.viewmodel.PilihAreaViewModel

fun CreationExtras.aplikasiParkirKu(): ParkirKuApp =
    this[APPLICATION_KEY] as ParkirKuApp

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer {
            PilihAreaViewModel(aplikasiParkirKu().container.repositoriParkir)
        }
    }
}