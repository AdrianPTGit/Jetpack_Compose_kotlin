package com.example.appnavegacion.ui.pantallas

import android.R
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.appnavegacion.data.Casa
import com.example.appnavegacion.data.RepositorioCasas

@Composable
fun pantallaFormulario(navController: NavController){

    var nombre: String by remember { mutableStateOf("") }
    var descripcion: String by remember { mutableStateOf("") }
    var imagenCasa by remember { mutableStateOf<Uri?>(null) }

    // Cear lanzador (Launcher) del selector de imagenes

    val launcher= rememberLauncherForActivityResult(contract = ActivityResultContracts.GetContent()){
        uri: Uri? -> imagenCasa=uri
    }

    Column (Modifier.padding(16.dp)) {

        Text("Registro de la nueva casa", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        // Construir el cuadro de texto
        /*
        * value= almacena el valor de la variable nombre*/
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre de la casa") },
            isError = nombre.isBlank()
        )//si esta en blanco da error


        Spacer(Modifier.height(8.dp))


        //boton seleccion imatgen

        Button(onClick =  {launcher.launch("image/*")})
        {
            Text("Seleccionar imagen")
        }
        //Vista previa imagen seleccionada

        imagenCasa?.let {

            Spacer(Modifier.height(8.dp))
            Image(

                painter= rememberAsyncImagePainter(it),
                contentDescription = "Imagen casa seleccionada",
                modifier= Modifier.fillMaxWidth().height(200.dp)
            )
        }
        //utilizamos la libreria coill. No viene con el sdk de android.

        // Construir el cuadro de texto
        /*
        * value= almacena el valor de la variable descripcion*/
        OutlinedTextField(
            value = descripcion,// Almacena el valor de la variable descricion
            onValueChange = { descripcion  = it },// Actualiza el valor de la variable descricion
            label = { Text("Descripcion de la casa") },// Etiqueta del campo
            isError = descripcion.length < 10
        )//si la longitud en caracteres de la descripcion es menor de
        //10 da error

        //Crear boton que compruebe que el nombre no este en blanco y la descricion sea mayor o igual a  10

        Spacer(Modifier.height(8.dp))


        Button(
            onClick = {
                if (nombre.isNotBlank() && descripcion.length >= 10 && imagenCasa!=null) {
                    //navController.popBackStack()

                    //crear objeto Casa

                    val nuevaCasa= Casa(
                        id = RepositorioCasas.listaCasas.size+1,
                        nombre=nombre,
                        imagenUri = imagenCasa,
                        imangenId = null,
                        descricion = descripcion
                    )
                    RepositorioCasas.agregarCasa(nuevaCasa)

                    navController.navigate("galeria")
                }
            }
        ) {
            Text("Guardar")
        }


    }
}