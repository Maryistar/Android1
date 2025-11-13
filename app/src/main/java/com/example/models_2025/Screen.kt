package com.example.models_2025

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Icon


//@Composable
//fun HomeScreen() {
//    Column (
//        modifier = Modifier.fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.SpaceEvenly
//    ){
//        Text(text = "My name is Maryis Perozo")
//        Image(
//            painter = painterResource(id = R.drawable.ic_launcher_foreground),
//            contentDescription = "image"
//        )
//
//    }
//    Box {
//        FooterBar()
//    }
//}

//private val Int.png: Int



@Composable
fun HomeScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ){
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ){
            Text(text = "my name is Maryis",
                style = TextStyle(
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Blue
                ))

            Image(
                painter = painterResource(id = R.drawable.kiut),
                contentDescription = "foto Maryis",
                modifier = Modifier.size(200.dp)
            )
            Text(text = "I am profesional in springboot",
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium
                ))
        }
        Box(
            modifier= Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(85.dp
                )
        ){
            FooterBar()
            }
        }
}

@Composable
fun FooterBar() {
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.Blue),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ){
        Item(icon = R.drawable.ic_home, label = "Inicio")
        Item(icon = R.drawable.ic_search, label = "Buscar")
        Item(icon = R.drawable.ic_profile, label = "Perfil")
    }
}

@Composable
fun Item(icon: Int, label: String) {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .padding(8.dp)
    ){
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            tint = Color.Yellow,
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = label,
            color = Color.Yellow,
            fontSize = 12.sp
        )
    }
    Box(){}
}

