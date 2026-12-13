package com.example.parkirku.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.parkirku.model.AreaParkir
import com.example.parkirku.model.JenisKendaraan
import com.example.parkirku.model.StatusSlot
import com.example.parkirku.repositori.RepositoriParkir

data class PilihAreaUiState(
    val daftarArea: List<AreaParkir> = emptyList(),
    val sisaKosong: Map<Int, Int> = emptyMap()
)

class PilihAreaViewModel(
    private val repositori: RepositoriParkir
) : ViewModel() {

    var uiState by mutableStateOf(PilihAreaUiState())
        private set

    fun muatArea(jenis: JenisKendaraan) {
        val area = repositori.getAreaByJenis(jenis)
        val sisa = area.associate { a ->
            a.id to repositori.getSlotByArea(a.id).count { it.status == StatusSlot.KOSONG }
        }
        uiState = PilihAreaUiState(daftarArea = area, sisaKosong = sisa)
    }
}