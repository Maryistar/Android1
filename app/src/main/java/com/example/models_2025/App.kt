package com.example.models_2025

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// ---------------------------
// MODELO DE DATOS
// ---------------------------
data class Foto(
    val id: Int,
    val descripcion: String,
    val imagenRes: Int,
    val Encabezado : String
)

val listaFotos = listOf(
    Foto(1, "Ubicado en el Cerro del Corcovado, en Río de Janeiro.\n" +
            "\n" +
            "Su construcción comenzó en 1922 y terminó en 1931, diseñada por el ingeniero brasileño Heitor da Silva Costa y el escultor francés Paul Landowski.\n" +
            "\n" +
            "Mide 38 metros de altura (incluyendo su base) y simboliza la fe y hospitalidad del pueblo brasileño.", R.drawable.cristoredentor, Encabezado = "Cristo Redentor(Brasil)"),
    Foto(2, "Construida en el siglo XV (alrededor de 1450) por el emperador inca Pachacútec.\n" +
            "\n" +
            "Fue una ciudad sagrada y residencia real, ubicada a más de 2.400 metros sobre el nivel del mar.\n" +
            "\n" +
            "Su arquitectura combina templos, terrazas agrícolas y canales de agua, adaptándose perfectamente al entorno natural.", R.drawable.machupichu, Encabezado = "Machu Picchu(Perú)"),
    Foto(3, "Mandado a construir en 1632 por el emperador mogol Shah Jahan en memoria de su esposa Mumtaz Mahal, quien murió al dar a luz.\n" +
            "\n" +
            "La construcción tardó más de 20 años y participaron más de 20.000 obreros.\n" +
            "\n" +
            "Está hecho de mármol blanco y decorado con piedras preciosas, representando el amor eterno.", R.drawable.muralla_china, Encabezado = "Muralla China(China)"),
    Foto(4, "Mandado a construir en 1632 por el emperador mogol Shah Jahan en memoria de su esposa Mumtaz Mahal, quien murió al dar a luz.\n" +
            "\n" +
            "La construcción tardó más de 20 años y participaron más de 20.000 obreros.\n" +
            "\n" +
            "Está hecho de mármol blanco y decorado con piedras preciosas, representando el amor eterno.", R.drawable.taj_mahal, Encabezado = "Taj Mahal(India)")
)

// ---------------------------
// NAVEGACIÓN
// ---------------------------
sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Details : Screen("details/{id}") {
        fun createRoute(id: Int) = "details/$id"
        const val arg = "id"
    }
    data object Settings : Screen("settings")
}

@Composable
fun App() {
    val nav = rememberNavController()
    AppNavGraph(navController = nav)
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToDetails = { id ->
                    navController.navigate(Screen.Details.createRoute(id))
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument(Screen.Details.arg) {
                    type = NavType.IntType
                }
            )
        ) { stackEntry ->
            val id = stackEntry.arguments?.getInt(Screen.Details.arg) ?: -1
            val foto = listaFotos.find { it.id == id }
            if (foto != null) {
                Details(foto = foto, onBack = { navController.popBackStack() })
            } else {
                Text("Foto no encontrada")
            }
        }

        composable(Screen.Settings.route) {
            Settings(onBack = { navController.popBackStack() })
        }
    }
}

// ---------------------------
// HOME SCREEN (CARRUSEL DE IMÁGENES)
// ---------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToDetails: (Int) -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "Las Maravillas del Mundo", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Desliza para ver las fotos", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(20.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(listaFotos) { foto ->
                    Card(
                        modifier = Modifier
                            .width(200.dp)
                            .height(140.dp)
                            .clickable { onNavigateToDetails(foto.id) },
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(8.dp)
                    ) {
                        Image(
                            painter = painterResource(foto.imagenRes),
                            contentDescription = foto.descripcion,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = onNavigateToSettings) {
                Text("Settings")
            }
        }
    }
}

// ---------------------------
// DETALLE DE FOTO
// ---------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Details(foto: Foto, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(
                        text = foto.Encabezado,
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 60.dp, vertical = 8.dp)
                    )}
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(foto.imagenRes),
                contentDescription = foto.descripcion,
                modifier = Modifier
                    .padding(5.dp )
                    .height(270.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = foto.descripcion,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(20.dp)
            )
            Button(onClick = { onBack() }) {
                Text("Volver")
            }
        }
    }
}

// ---------------------------
// SETTINGS (VACÍO POR AHORA)
// ---------------------------
@Composable
fun Settings(onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Pantalla de configuración")
        Button(onClick = { onBack() }) {
            Text("Volver")
        }
    }
}
