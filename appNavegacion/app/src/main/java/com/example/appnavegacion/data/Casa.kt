package com.example.appnavegacion.data

import android.net.Uri
import androidx.compose.runtime.mutableStateListOf
import com.example.appnavegacion.R

data class Casa (
    val id : Int,
    val nombre : String,
    val imangenId : Int?,
    val descricion : String,
    val imagenUri : Uri?

)

 object RepositorioCasas{

     val listaCasas = mutableStateListOf(

         Casa(1, "Casa Mediterranea", R.drawable.casa1, "Casa lumninosa junto al mar",null),
         Casa(2, "Casa Rustica", R.drawable.casa2, "Ambiente calido en la montana", null),
         Casa(3, "Casa Moderna", R.drawable.casa3, "Diseno minmalista y elegante", null),
     )

//     fun getCasaPorId(id : Int):Casa? {
//
//         for (casa in listaCasas) {
//
//             if (casa.id == id) {
//
//                 return casa
//             }
//         }
//         return null; // devuelve null cuando el id casa no existe
//     }

     fun getCasaPorId(id:Int):Casa? = listaCasas.find { it.id==id }

     fun agregarCasa(casa: Casa){
         listaCasas.add(casa)
     }
 }

