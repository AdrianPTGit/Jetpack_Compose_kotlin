package com.example.appnavegacion

import android.R.attr.type
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appnavegacion.data.Casa
import com.example.appnavegacion.ui.pantallas.pantallaDetalleCasa
import com.example.appnavegacion.ui.pantallas.pantallaFormulario
import com.example.appnavegacion.ui.pantallas.pantallaGaleria
import com.example.appnavegacion.ui.pantallas.pantallaInicio
import com.example.appnavegacion.ui.pantallas.pantallaInfo
import com.example.appnavegacion.ui.theme.AppNavegacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           casasAPP()
        }
    }
}

@Composable
fun casasAPP(){
    // crear navegador
    val navController = rememberNavController()
    // la val navController guarda un navegador de navegacion
    // rememberNavController() -> lo recuerda entre pantallas y recomposiciones cada vez que se dibuja
    // la pantalla en toda la aplicacion.

    // crear contenedor de navegacion donde se definen las rutas de navegacion de las pantallas de
    // la aplicacion

    NavHost(
        navController=navController, //navegador creado antes
        startDestination = "inicio"
    ){
        composable("Inicio"){ pantallaInicio(navController) }
        composable ("Info"){ pantallaInfo(navController)}
        composable ("Galeria"){ pantallaGaleria(navController) }
        composable ("FORMULARIO"){ pantallaFormulario(navController) }
        composable ("detalle/{id}", arguments = listOf(navArgument("id"){
            type= NavType.IntType
        })){
            backStackEntry ->
            val id=backStackEntry.arguments?.getInt("id")?:0
            pantallaDetalleCasa(navController, id)
        }

        }

    }

