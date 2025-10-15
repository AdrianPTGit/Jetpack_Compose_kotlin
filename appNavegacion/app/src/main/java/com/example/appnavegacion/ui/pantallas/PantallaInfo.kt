package com.example.appnavegacion.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable

fun pantallaInfo(navController: NavController){

    Column (
        modifier = Modifier.fillMaxSize().padding(16.dp), // dimesion columna
        verticalArrangement = Arrangement.Center, //alineacion vertical centrada
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        //boton atras
        Button(onClick = {navController.popBackStack()},
            modifier = Modifier.align(Alignment.Start), // posiciona el boton
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
            contentColor = MaterialTheme.colorScheme.onSecondary,//color letra
            containerColor =  MaterialTheme.colorScheme.secondary//color fondo
            )) {Text("Volver atras") }
        Spacer(modifier = Modifier.height(32.dp)) // espacio en blanco

        Text("Desarrolado por APT y tutorial de pildorasInformaticas",
            style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp)) // espacio en blanco

        Text("App de ejemplo creada para explicar navegacion con Jetpack compose")
    }//cierre Column

    }


