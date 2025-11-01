package com.example.appnavegacion.ui.pantallas


import android.R.attr.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.appnavegacion.data.RepositorioCasas
import com.example.appnavegacion.R

@Composable

fun pantallaGaleria(navController: NavController) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp))

    { item{
        Spacer(modifier = Modifier.height(55.dp))
    }
        items(RepositorioCasas.listaCasas.size) { index ->
            val casa = RepositorioCasas.listaCasas[index]

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable { navController.navigate("detalle/${casa.id}")}
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    if(casa.imagenUri!=null) {
                        Image(
                           // painter = painterResource(id = casa.imangenId),
                            painter = rememberAsyncImagePainter(casa.imagenUri),
                            contentDescription = casa.nombre,
                            modifier = Modifier.size(80.dp)
                        )
                    }else{
                        Image(
                            painter = painterResource(id = casa.imangenId?:R.drawable.casa1),
                           // painter = rememberAsyncImagePainter(casa.imagenUri),
                            contentDescription = casa.nombre,
                            modifier = Modifier.size(80.dp)
                        )
                    }
                    Spacer(modifier = Modifier.padding(16.dp))
                    Column {
                        Text(casa.nombre, style = MaterialTheme.typography.titleMedium)
                        Text(casa.descricion, maxLines = 2)//muestra el texto en 2 lineas como maximo
                    }
                }
            }
        }
        item{
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {navController.popBackStack()},

                modifier = Modifier
                    .fillMaxWidth().
                        padding(horizontal = 16.dp),
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onSecondary,
                containerColor =  MaterialTheme.colorScheme.secondary
                ))  {
                Text("Volver al inicio")
            }
        }
    }
}