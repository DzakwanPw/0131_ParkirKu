package com.example.parkirku.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.parkirku.model.JenisKendaraan

@Composable
fun BerandaScreen(onPilihJenis: (JenisKendaraan) -> Unit) {
    Scaffold { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Pilih Jenis Parkir", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(24.dp))
            Button(onClick = { onPilihJenis(JenisKendaraan.MOTOR) }, modifier = Modifier.fillMaxWidth().height(80.dp)) { Text("Parkir Motor") }
            Spacer(Modifier.height(16.dp))
            Button(onClick = { onPilihJenis(JenisKendaraan.MOBIL) }, modifier = Modifier.fillMaxWidth().height(80.dp)) { Text("Parkir Mobil") }
        }
    }
}