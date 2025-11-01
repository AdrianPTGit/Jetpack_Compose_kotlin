package com.example.appnavegacion.ui.pantallas

import androidx.compose.foundation.Image
import com.example.appnavegacion.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.appnavegacion.data.RepositorioCasas

@Composable
fun pantallaDetalleCasa(navController: NavController, id: Int) {
    val casa = RepositorioCasas.getCasaPorId(id) ?: return // evita error si el id no existe

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(55.dp))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.Start),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                contentColor = MaterialTheme.colorScheme.onSecondary,
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text("Volver atrás")
        }
        Spacer(modifier = Modifier.height(35.dp))
        Text(casa.nombre, style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentAlignment = Alignment.Center
        ) {
            if(casa.imagenUri!=null) {


                Image(
                    painter = rememberAsyncImagePainter(casa.imagenUri),
                    contentDescription = casa.nombre
                )

            } else{
                Image(
                    painter = painterResource(id=casa.imangenId?: R.drawable.casa1),
                    //painter = rememberAsyncImagePainter(casa.imagenUri),
                    contentDescription = casa.nombre
                )
            }
            }
        Spacer(modifier = Modifier.height(20.dp))

        Text(casa.descricion, style = MaterialTheme.typography.titleMedium)
    }
}
