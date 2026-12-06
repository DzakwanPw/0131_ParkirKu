package com.example.parkirku.repositori


import com.example.parkirku.model.AreaParkir
import com.example.parkirku.model.JenisKendaraan
import com.example.parkirku.model.SlotParkir
import com.example.parkirku.model.StatusSlot

// Kontrak data: layar dan ViewModel hanya mengenal interface ini.
// Nanti implementasinya diganti ke API tanpa mengubah layar.
interface RepositoriParkir {
    fun getAreaByJenis(jenis: JenisKendaraan): List<AreaParkir>
    fun getSlotByArea(areaId: Int): List<SlotParkir>
}

// Data sementara di memori (belum terhubung ke API).
class RepositoriParkirSementara : RepositoriParkir {

    // 3 area motor dan 2 area mobil, sesuai rancangan
    private val daftarArea = listOf(
        AreaParkir(1, "Parkir Motor A", JenisKendaraan.MOTOR),
        AreaParkir(2, "Parkir Motor B", JenisKendaraan.MOTOR),
        AreaParkir(3, "Parkir Motor C", JenisKendaraan.MOTOR),
        AreaParkir(4, "Parkir Mobil A", JenisKendaraan.MOBIL),
        AreaParkir(5, "Parkir Mobil B", JenisKendaraan.MOBIL)
    )

    private val daftarSlot: List<SlotParkir> = buatSlot()

    // Slot dibuat dengan perulangan, bukan ditulis satu per satu.
    // Motor: 3 baris x 10 slot. Mobil: 2 baris x 6 slot.
    private fun buatSlot(): List<SlotParkir> {
        val hasil = mutableListOf<SlotParkir>()
        var idSlot = 1
        for (area in daftarArea) {
            val huruf = area.namaArea.last()
            val jumlahBaris = if (area.jenis == JenisKendaraan.MOTOR) 3 else 2
            val slotPerBaris = if (area.jenis == JenisKendaraan.MOTOR) 10 else 6
            for (b in 1..jumlahBaris) {
                val baris = "$huruf$b"
                for (n in 1..slotPerBaris) {
                    val nomor = n.toString().padStart(2, '0')
                    // status bervariasi hanya agar tampilan mudah diuji
                    val status = when {
                        idSlot % 7 == 0 -> StatusSlot.TERISI
                        idSlot % 5 == 0 -> StatusSlot.DIPESAN
                        else -> StatusSlot.KOSONG
                    }
                    hasil.add(SlotParkir(idSlot, area.id, baris, "$baris-$nomor", status))
                    idSlot++
                }
            }
        }
        return hasil
    }

    override fun getAreaByJenis(jenis: JenisKendaraan): List<AreaParkir> {
        return daftarArea.filter { it.jenis == jenis }
    }

    override fun getSlotByArea(areaId: Int): List<SlotParkir> {
        return daftarSlot.filter { it.areaId == areaId }
    }
}