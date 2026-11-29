package com.example.parkirku.model


enum class JenisKendaraan { MOTOR, MOBIL }
enum class StatusSlot { KOSONG, DIPESAN, TERISI }
enum class StatusReservasi { DIPESAN, AKTIF, SELESAI, DIBATALKAN }

data class Kendaraan(
    val id: Int = 0,
    val platNomor: String,
    val jenis: JenisKendaraan,
    val merek: String,
    val fotoPath: String? = null
)

data class AreaParkir(
    val id: Int,
    val namaArea: String,
    val jenis: JenisKendaraan
)

data class SlotParkir(
    val id: Int,
    val areaId: Int,
    val baris: String,
    val kodeSlot: String,
    val status: StatusSlot = StatusSlot.KOSONG
)