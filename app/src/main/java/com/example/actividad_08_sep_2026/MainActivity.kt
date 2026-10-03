package com.example.actividad_08_sep_2026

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
import com.example.actividad_08_sep_2026.Composables.ContadorCafe
import com.example.actividad_08_sep_2026.Composables.FichaEstudiante
import com.example.actividad_08_sep_2026.Composables.PracticaDatos
import com.example.actividad_08_sep_2026.ui.theme.Actividad_08_sep_2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Actividad_08_sep_2026Theme {
                PracticaDatos()
                }
            }
        }
    }

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Actividad_08_sep_2026Theme {
        Greeting("Android")
    }
}

//CODIGO DE PERFIL DE ESTUDIANTE PRIMERA PRACTICA
/*
@Composable
fun Greeting(name: String) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.app_icon),
                contentDescription = "Imagen",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(250.dp)
                    .clip(CircleShape)
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Hello $name",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(50.dp)
            )
        }
    }
}


/*@Composable
fun Boton() {
    Button(onClick = {}) {
        Text(text = "Soy un boton")
    }
}*/


/*@Composable
fun ContadorApp() {

    var contador by remember {
        mutableStateOf(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Contador",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = contador.toString(),
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = {
                    contador--
                }
            ) {
                Text("-")
            }

            Button(
                onClick = {
                    contador++
                }
            ) {
                Text("+")
            }
        }
    }
}*/


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Greeting("Compose")
    //Boton()
    //ContadorApp()
}
*/