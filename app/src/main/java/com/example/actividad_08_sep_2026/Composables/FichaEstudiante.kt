package com.example.actividad_08_sep_2026.Composables


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FichaEstudiante() {

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mi Ficha")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(12.dp)
        ) {

            TarjetaPerfil()
        }
    }
}


@Composable
fun TarjetaPerfil() {

    // -------------------------
    // ESTADOS
    // -------------------------

    var nombre by remember {
        mutableStateOf("")
    }

    var carrera by remember {
        mutableStateOf("")
    }

    var semestre by remember {
        mutableStateOf(1)
    }

    var likes by remember {
        mutableStateOf(0)
    }


    // -------------------------
    // TARJETA PRINCIPAL
    // -------------------------

    Card(
        modifier = Modifier
            .fillMaxWidth(),

        shape = RoundedCornerShape(12.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {


            // =================================================
            // AVATAR
            // =================================================

            Box(
                contentAlignment = Alignment.Center,

                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            ) {

                val inicial = nombre
                    .firstOrNull()
                    ?.uppercase()
                    ?: "A"

                Text(
                    text = inicial,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold
                )
            }


            Spacer(
                modifier = Modifier.height(8.dp)
            )


            // =================================================
            // INFORMACIÓN DEL ESTUDIANTE
            // =================================================

            Text(
                text = nombre.ifEmpty {
                    "Victor Flores"
                },
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = carrera.ifEmpty {
                    "Ing. Electronica y Computacion"
                },
                fontSize = 14.sp,
                color = Color.Gray
            )

            Text(
                text = "$semestre° Semestre",
                fontSize = 14.sp,
                color = Color.Gray
            )


            Spacer(
                modifier = Modifier.height(16.dp)
            )


            // =================================================
            // CAMPO NOMBRE
            // =================================================

            OutlinedTextField(
                value = nombre,

                onValueChange = {
                    nombre = it
                },

                label = {
                    Text("Nombre")
                },

                placeholder = {
                    Text("Nombre completo")
                },

                singleLine = true,

                modifier = Modifier
                    .fillMaxWidth()
            )


            Spacer(
                modifier = Modifier.height(8.dp)
            )


            // =================================================
            // CAMPO CARRERA
            // =================================================

            OutlinedTextField(
                value = carrera,

                onValueChange = {
                    carrera = it
                },

                label = {
                    Text("Carrera")
                },

                placeholder = {
                    Text("Carrera")
                },

                singleLine = true,

                modifier = Modifier
                    .fillMaxWidth()
            )


            Spacer(
                modifier = Modifier.height(12.dp)
            )


            // =================================================
            // SEMESTRES
            // =================================================

            Text(
                text = "Semestre",
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
            )


            Spacer(
                modifier = Modifier.height(6.dp)
            )


            // Primera fila de semestres
            Row(
                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                FilterChip(
                    selected = semestre == 1,

                    onClick = {
                        semestre = 1
                    },

                    label = {
                        Text("1°")
                    }
                )

                FilterChip(
                    selected = semestre == 2,

                    onClick = {
                        semestre = 2
                    },

                    label = {
                        Text("2°")
                    }
                )

                FilterChip(
                    selected = semestre == 3,

                    onClick = {
                        semestre = 3
                    },

                    label = {
                        Text("3°")
                    }
                )

                FilterChip(
                    selected = semestre == 4,

                    onClick = {
                        semestre = 4
                    },

                    label = {
                        Text("4°")
                    }
                )
            }


            // Segunda fila de semestres

            Row(
                modifier = Modifier
                    .fillMaxWidth(),

                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                FilterChip(
                    selected = semestre == 5,

                    onClick = {
                        semestre = 5
                    },

                    label = {
                        Text("5°")
                    }
                )

                FilterChip(
                    selected = semestre == 6,

                    onClick = {
                        semestre = 6
                    },

                    label = {
                        Text("6°")
                    }
                )

                FilterChip(
                    selected = semestre == 7,

                    onClick = {
                        semestre = 7
                    },

                    label = {
                        Text("7°")
                    }
                )

                FilterChip(
                    selected = semestre == 8,

                    onClick = {
                        semestre = 8
                    },

                    label = {
                        Text("8°")
                    }
                )
            }


            Spacer(
                modifier = Modifier.height(12.dp)
            )


            // =================================================
            // ME GUSTA
            // =================================================

            Text(
                text = "Me gusta",
                fontWeight = FontWeight.Bold
            )


            Spacer(
                modifier = Modifier.height(4.dp)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth(),

                verticalAlignment = Alignment.CenterVertically,

                horizontalArrangement = Arrangement.Center
            ) {

                // MENOS
                Button(
                    onClick = {
                        if (likes > 0) {
                            likes--
                        }
                    },

                    modifier = Modifier.size(50.dp)
                ) {

                    Text(
                        text = "−",
                        fontSize = 20.sp
                    )
                }


                // CONTADOR
                Text(
                    text = likes.toString(),

                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,

                    modifier = Modifier
                        .padding(
                            horizontal = 30.dp
                        )
                )


                // MÁS
                Button(
                    onClick = {
                        likes++
                    },

                    modifier = Modifier.size(50.dp)
                ) {

                    Text(
                        text = "+",
                        fontSize = 20.sp
                    )
                }
            }


            Spacer(
                modifier = Modifier.height(16.dp)
            )


            // =================================================
            // BOTÓN GUARDAR
            // =================================================

            Button(
                onClick = {
                    // Acción de guardar
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {

                Text(
                    text = "Guardar",
                    fontSize = 16.sp
                )
            }
        }
    }
}