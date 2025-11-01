package com.example.appnavegacion.ui.pantallas

import android.R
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun pantallaInicio(navController:NavController){

    Column(
            modifier = Modifier.fillMaxSize().padding(16.dp), // dimesion columna
            verticalArrangement = Arrangement.Center, //alineacion vertical centrada
            horizontalAlignment = Alignment.CenterHorizontally
    ){//lave Column
        //elementos botones y texto

        // elemento texto
        Text("Bienvenido a la galeria de casas", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(24.dp)) // espacio en blanco

        //boton ver galeria
        Button(onClick = {navController.navigate("Galeria")},
            shape = RectangleShape,//forma completamente rectangular
            colors = ButtonDefaults.buttonColors(
            contentColor = MaterialTheme.colorScheme.onSecondary,
            containerColor =  MaterialTheme.colorScheme.secondary
        )) {Text("Ver galeria") }
            // si al principio Button da error es por que le falta un evento asociadoa al boton.

        Spacer(modifier = Modifier.height(16.dp)) // espacio en blanco

        //boton sobre la app
        Button(onClick = {

            navController.navigate("info")

        }, shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
            contentColor = MaterialTheme.colorScheme.onSecondary,//color letra
            containerColor =  MaterialTheme.colorScheme.secondary//color fondo
        )) {Text("Sobre la app") }

        Spacer(modifier = Modifier.height(16.dp)) // espacio en blanco

        //boton sobre la app
        Button(onClick = {

            navController.navigate("formulario")

        }, shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onSecondary,//color letra
                containerColor =  MaterialTheme.colorScheme.secondary//color fondo
            )) {Text("Registrar nueva casa") }

    }//cierre Column

}