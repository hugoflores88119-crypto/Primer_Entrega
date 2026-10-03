package com.example.actividad_08_sep_2026.Composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// =====================================================
// COMPOSABLE PRINCIPAL
// =====================================================

@Composable
fun PracticaDatos() {

    // Estados principales

    var nombre by remember {
        mutableStateOf("")
    }

    var edad by remember {
        mutableStateOf("")
    }

    var ciudad by remember {
        mutableStateOf("")
    }


    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {


        // =================================================
        // COMPOSABLE 1 - MOSTRAR DATOS
        // =================================================

        MostrarDatos(
            nombre = nombre,
            edad = edad,
            ciudad = ciudad
        )


        // Espacio para separar la información
        // de los campos de entrada

        Spacer(
            modifier = Modifier.size(20.dp)
        )


        // =================================================
        // COMPOSABLE 2 - NOMBRE
        // =================================================

        CampoNombre(
            nombre = nombre,

            onNombreChange = {
                nombre = it
            }
        )


        // =================================================
        // COMPOSABLE 3 - EDAD
        // =================================================

        CampoEdad(
            edad = edad,

            onEdadChange = {
                edad = it
            }
        )


        // =================================================
        // COMPOSABLE 4 - CIUDAD
        // =================================================

        CampoCiudad(
            ciudad = ciudad,

            onCiudadChange = {
                ciudad = it
            }
        )
    }
}


// =====================================================
// COMPOSABLE 1
// MOSTRAR LOS DATOS
// =====================================================

@Composable
fun MostrarDatos(
    nombre: String,
    edad: String,
    ciudad: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth(),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,

            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {


            // =================================================
            // AVATAR
            // =================================================

            Box(
                contentAlignment = Alignment.Center,

                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            ) {

                val inicial = nombre
                    .firstOrNull()
                    ?.uppercase()
                    ?: "?"

                Text(
                    text = inicial,

                    fontSize = 38.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color.DarkGray
                )
            }


            // Espacio debajo del avatar

            Spacer(
                modifier = Modifier.size(8.dp)
            )


            // =================================================
            // NOMBRE
            // =================================================

            Text(
                text = nombre.ifEmpty {
                    "Sin nombre"
                },

                fontSize = 20.sp,

                fontWeight = FontWeight.Bold
            )


            // =================================================
            // EDAD
            // =================================================

            Text(
                text = "Edad: ${
                    edad.ifEmpty {
                        "--"
                    }
                }",

                fontSize = 15.sp,

                color = Color.Gray
            )


            // =================================================
            // CIUDAD
            // =================================================

            Text(
                text = "Ciudad: ${
                    ciudad.ifEmpty {
                        "--"
                    }
                }",

                fontSize = 15.sp,

                color = Color.Gray
            )
        }
    }
}


// =====================================================
// COMPOSABLE 2
// CAMPO NOMBRE
// =====================================================

@Composable
fun CampoNombre(
    nombre: String,
    onNombreChange: (String) -> Unit
) {

    OutlinedTextField(

        value = nombre,

        onValueChange = {
            onNombreChange(it)
        },

        label = {
            Text("Nombre")
        },

        placeholder = {
            Text("Escribe tu nombre")
        },

        singleLine = true,

        modifier = Modifier
            .fillMaxWidth()
    )
}


// =====================================================
// COMPOSABLE 3
// CAMPO EDAD
// =====================================================

@Composable
fun CampoEdad(
    edad: String,
    onEdadChange: (String) -> Unit
) {

    OutlinedTextField(

        value = edad,

        onValueChange = {
            onEdadChange(it)
        },

        label = {
            Text("Edad")
        },

        placeholder = {
            Text("Escribe tu edad")
        },

        singleLine = true,

        modifier = Modifier
            .fillMaxWidth()
    )
}


// =====================================================
// COMPOSABLE 4
// CAMPO CIUDAD
// =====================================================

@Composable
fun CampoCiudad(
    ciudad: String,
    onCiudadChange: (String) -> Unit
) {

    OutlinedTextField(

        value = ciudad,

        onValueChange = {
            onCiudadChange(it)
        },

        label = {
            Text("Ciudad")
        },

        placeholder = {
            Text("Escribe tu ciudad")
        },

        singleLine = true,

        modifier = Modifier
            .fillMaxWidth()
    )
}