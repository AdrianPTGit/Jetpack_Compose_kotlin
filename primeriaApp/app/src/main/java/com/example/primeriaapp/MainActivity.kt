package com.example.primeriaapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImangenEnBox()
        }
    }
}
@Composable
fun PrimerComposable() {
    // Column organiza sus elementos de manera vertical
    Column {
        // Spacer crea un espacio vertical de 35.dp entre elementos
        // Solo funciona correctamente dentro de layouts como Column o Row
        Spacer(modifier = Modifier.height(35.dp))

        // Row organiza sus elementos de manera horizontal
        Row(modifier = Modifier.padding(top = 35.dp)) {
            Text(text = "Fila 1") // Primer texto en la fila
            Spacer(modifier = Modifier.width(55.dp)) // Espacio horizontal entre textos
            Text(text = "Fila 2")
            Spacer(modifier = Modifier.width(55.dp))
            Text(text = "Fila 3")
            Spacer(modifier = Modifier.width(55.dp))
        }

        // Nueva columna que ocupa todo el espacio disponible en pantalla
        // y deja un margen superior de 35.dp
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 35.dp)
        ) {
            // Aunque se define un Spacer horizontal, dentro de una Column
            // no tiene efecto visual (debería usarse height para separar verticalmente)
            Spacer(modifier = Modifier.width(55.dp))

            // Fila interna con varios textos y espacios entre ellos
            Row(modifier = Modifier.padding(top = 55.dp)) {
                Text(text = "Fila 1")
                Spacer(modifier = Modifier.width(55.dp))
                Text(text = "Fila 2")
                Spacer(modifier = Modifier.width(55.dp))
                Text(text = "Fila 3")
                Spacer(modifier = Modifier.width(55.dp))
                Text(text = "Fila 4")
            }
        }
    }
}
@Composable
fun ComposableConBox(){//modifier= Modifier.fillMaxSize() asi Box ocupa toda la pantalla
    Box (modifier= Modifier
        .fillMaxSize()
        .padding(top = 35.dp, bottom = 25.dp, start = 25.dp, end = 25.dp)){
    /* Box--> contenedor de elementos que funciona aplilando capas de elementos una soble otra,
    permite situar elementos en cualquier parte del Box o pantalla*/
        Text(text="Elemento arriba izquierda", Modifier.align(Alignment.TopStart))
        Text(text="Elemento centro ", Modifier.align(Alignment.Center))
        Text(text="Elemento centro Elemento centro", Modifier.align(Alignment.Center))/*
        como Box apila los elementos por capas al colocar dos elementos alineados al centro aparecen
        uno en cima del otro*/
        Text(text="Elemento abajo derecha", Modifier.align(Alignment.BottomEnd))



    }
}

/*
 * Box: dibuja elementos en orden → primero la Image, luego el Text → el texto queda encima.
 * fillMaxWidth(): el texto ocupa todo el ancho, pero no toda la altura.
 * background(Color.Black.copy(alpha = 0.4f)): banda negra semitransparente que mejora la legibilidad.
 * align(Alignment.Center): centra el texto en el medio de la imagen.
 */

//private fun BoxScope.Color(color: Any): Color {}

@Composable
fun ImangenEnBox(){

    // Declarar variable color fondo interfaz

    // val colorFondoInterfaz=Color.White Eto es valido pero habria que actualizar de forma manual
    //la interfaz grafica.

    var colorFondoInterfaz by remember { mutableStateOf(Color.White) }    // el metodo Remember
    var posicionTexto by remember { mutableStateOf(Offset(0f,0f)) } /*
    indica donde se encuentra la posicion del texto en cualquier momento*/

    // Medir y posicionar elementos en la pantalla del dispositivo
    var anchoPantallaDispositivo by remember { mutableStateOf(0f) }
    var altoPantallaDispositivo by remember { mutableStateOf(0f) }
    var anchoTexto by remember { mutableStateOf(0f) }
    var altoTexto by remember { mutableStateOf(0f) }



    // by -->  delega la gestion en otro metodo. Necesita metodo get importar --> import androidx.compose.runtime.getValue
    Box(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
        .background(colorFondoInterfaz)
        .onGloballyPositioned { coordinates ->
            altoPantallaDispositivo = coordinates.size.height.toFloat()
            anchoPantallaDispositivo = coordinates.size.width.toFloat()



        }
    ){
       /* Image(
            painter = painterResource(id = R.drawable.flor),
            contentDescription = "Imagen de una margarita morada",
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxSize()
        )*/

        // Hacer zoomIn o ZoomOut soble una imagen
        zoomImagen()

        Text(text="Margaritas Moradas y naranjas",
            fontSize = 24.sp,
            color= Color.White,
            textAlign = TextAlign.Center,
//            modifier = Modifier
//                .align(Alignment.Center)
//                .fillMaxWidth()
//                .background(Color.Black.copy(alpha = 0.4f)) // opcional: mejora contraste
//                .padding(12.dp))
            modifier = Modifier
                // 'onGloballyPositioned' se ejecuta una vez que el elemento (en este caso el texto)
                // ha sido dibujado y tiene un tamaño y posición conocidos en la pantalla.
                .onGloballyPositioned { coordinates ->

                    // Guardamos el ancho y alto actuales del texto en variables de estado (Float)
                    // Esto nos permitirá calcular su posición posteriormente.
                    anchoTexto = coordinates.size.width.toFloat()
                    altoTexto = coordinates.size.height.toFloat()

                    // Comprobamos si aún no hemos establecido una posición inicial para el texto.
                    // Offset(0f, 0f) significa que el texto está en la posición (x=0, y=0),
                    // es decir, en la esquina superior izquierda.
                    if (posicionTexto == Offset(0f, 0f) &&
                        anchoPantallaDispositivo > 0 &&
                        altoPantallaDispositivo > 0
                    ) {
                        // Calculamos la posición necesaria para centrar el texto en la pantalla:
                        // (anchoPantalla - anchoTexto) / 2 → centra horizontalmente
                        // (altoPantalla - altoTexto) / 2   → centra verticalmente
                        posicionTexto = Offset(
                            (anchoPantallaDispositivo - anchoTexto) / 2,
                            (altoPantallaDispositivo - altoTexto) / 2
                        )
                    }
                }

                .offset {//este offset pertenece a Modifier, no a la clase Offset.
                    IntOffset(posicionTexto.x.toInt(), posicionTexto.y.toInt())/*
                la posicioon que queremos que se desplace el texto se indica en dp de tipo Int, como
                Offset trabaja con decimales hay quer convertir esos decimales de x e y a tipo Int.
                */
                }
                .pointerInput(Unit) { /* Unit -> key(clave) identificador que se utiliza en este
            casso concreto cuando se debe reiniciar pointerInput*/
                    detectDragGestures { change, dragAmount ->

                        change.consume()/*al poner el dedo soble otros objetos pueden responder a otros
                    eventos. Con el dedo pulsando la pantalla mientras arrastramos podemos activar
                    eventos en otros objetos diferentes*/

                        posicionTexto += Offset(dragAmount.x, dragAmount.y)
                    }
                }
                .background(Color.Black.copy(alpha = 0.4f))

                // opcional: mejora contraste
//                .padding(12.dp))
        )
        Button(
            onClick = { colorFondoInterfaz = colorAleatorioRGB() },
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(40.dp),

        ){
            Text(text = "cambiar color fondo")
        }
    }
}


@Composable
@Preview // Permite ver una vista previa en Android Studio sin ejecutar la app
fun ComposablePreview() {
    // Llama a tu primer Composable definido, pero está comentado
    // PrimerComposable()

    // Llama a un Composable que usa un Box con elementos alineados, también comentado
    // ComposableConBox()

    // Llama al Composable que muestra la imagen con texto encima
    ImangenEnBox()
}

fun colorAleatorioRGB():Color{

    // crear un color aleaorio RGB 0...255
    val rojo=(0..255).random() //crea un numero aleatorio de 0 entre 200
    val verde=(0..255).random()
    val azul=(0..255).random()

    return  Color(red=rojo, green=verde, blue=azul)

}

/*&fun colorAleatorioHEX(): Long {
    return (0xFFFFFFL .. 0xFFFFFFL).random()
}*/
@Composable
fun zoomImagen(){
    // Al hacer zoomIn modificamos el tamano de la imagen y su posicion en pantalla
    // Escala imagen
    var escalaImagen by remember { mutableStateOf(1f) }//1f es el tamano original de la imagen

    //posicion imagen
    var posicionImagen by remember { mutableStateOf(Offset(0f,0f))}

    // Ubicamos la imagen dentro de otro Box.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                // Detecta gestos multitáctiles: zoom + desplazamiento
                detectTransformGestures { _, desplazamiento, zoom, _ ->

                    // Aplica el factor de zoom acumulativo
                    escalaImagen *= zoom

                    // Aplica el desplazamiento acumulativo
                    posicionImagen += desplazamiento
                }
            },
        contentAlignment = Alignment.Center // 👈 Ojo: aquí no lleva llaves {}
    ) {
        Image(
            painter = painterResource(id = R.drawable.flor),
            contentDescription = "Imagen de una margarita morada",
            modifier = Modifier.graphicsLayer(
                // Escalado horizontal limitado entre 0.5x y 3x
                scaleX = escalaImagen.coerceIn(0.5f, 3f),
                // Escalado vertical limitado igual
                scaleY = escalaImagen.coerceIn(0.5f, 3f),
                // Desplazamiento horizontal
                translationX = posicionImagen.x,
                // Desplazamiento vertical
                translationY = posicionImagen.y
            )
        )
    }



}