package com.example.parkirku.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.parkirku.model.JenisKendaraan
import com.example.parkirku.view.BerandaScreen
import com.example.parkirku.view.LoginScreen
import com.example.parkirku.view.PilihAreaScreen
import com.example.parkirku.viewmodel.PilihAreaViewModel
import com.example.parkirku.viewmodel.provider.PenyediaViewModel

enum class Halaman { Login, Beranda, PilihArea }

@Composable
fun PetaNavigasi(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Halaman.Login.name) {

        composable(Halaman.Login.name) {
            LoginScreen(onLogin = {
                navController.navigate(Halaman.Beranda.name) {
                    popUpTo(Halaman.Login.name) { inclusive = true }
                }
            })
        }

        composable(Halaman.Beranda.name) {
            BerandaScreen(onPilihJenis = { jenis ->
                navController.navigate("${Halaman.PilihArea.name}/${jenis.name}")
            })
        }

        composable(
            route = "${Halaman.PilihArea.name}/{jenis}",
            arguments = listOf(navArgument("jenis") { type = NavType.StringType })
        ) { entry ->
            val jenis = JenisKendaraan.valueOf(entry.arguments?.getString("jenis") ?: "MOTOR")
            val viewModel: PilihAreaViewModel = viewModel(factory = PenyediaViewModel.Factory)
            LaunchedEffect(jenis) { viewModel.muatArea(jenis) }
            val state = viewModel.uiState
            PilihAreaScreen(
                jenis = jenis,
                daftarArea = state.daftarArea,
                sisaKosong = state.sisaKosong,
                onAreaDipilih = { },
                onKembali = { navController.popBackStack() }
            )
        }
    }
}