
package com.example.appnativaavillota

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val VerdeOlivo = Color(0xFF596B48)
private val VerdeOscuro = Color(0xFF36452F)
private val Beige = Color(0xFFF4F1E8)
private val VerdeClaro = Color(0xFFDDE5D0)
private val Gris = Color(0xFF626A5D)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AplicacionNativa()
        }
    }
}

@Composable
fun AplicacionNativa() {

    var pantalla by rememberSaveable {
        mutableStateOf("inicio")
    }

    var nombre by rememberSaveable {
        mutableStateOf("")
    }

    var mensaje by rememberSaveable {
        mutableStateOf("")
    }

    var error by rememberSaveable {
        mutableStateOf(false)
    }

    BackHandler(enabled = pantalla != "inicio") {
        pantalla = "inicio"
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = VerdeOlivo,
            background = Beige,
            surface = Color.White,
            onSurface = VerdeOscuro
        )
    ) {
        Scaffold(
            containerColor = Beige
        ) { paddingInterno ->

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingInterno)
            ) {
                if (pantalla == "inicio") {

                    PantallaInicio(
                        nombre = nombre,
                        mensaje = mensaje,
                        error = error,
                        cambiarNombre = {
                            nombre = it
                            error = false
                            mensaje = ""
                        },
                        saludar = {
                            if (nombre.isBlank()) {
                                error = true
                                mensaje = ""
                            } else {
                                error = false
                                mensaje =
                                    "¡Hola, ${nombre.trim()}! " +
                                            "Bienvenido a mi aplicación."
                            }
                        },
                        navegar = {
                            pantalla = "informacion"
                        }
                    )

                } else {

                    PantallaInformacion(
                        regresar = {
                            pantalla = "inicio"
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaInicio(
    nombre: String,
    mensaje: String,
    error: Boolean,
    cambiarNombre: (String) -> Unit,
    saludar: () -> Unit,
    navegar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "DESARROLLO DE APLICACIONES MÓVILES",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = VerdeOlivo,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(
                id = R.drawable.android_ilustracion
            ),
            contentDescription = "Celular con objeto 3D",
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .background(
                    VerdeClaro,
                    RoundedCornerShape(24.dp)
                )
                .padding(12.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Explora Android",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = VerdeOscuro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Ariana Elizabeth Villota Jácome",
            fontSize = 15.sp,
            color = Gris,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Escuela Politécnica Nacional",
            fontSize = 13.sp,
            color = Gris
        )

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "¡Bienvenido!",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = VerdeOscuro
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Ingresa tu nombre para comenzar.",
                    color = Gris,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = nombre,
                    onValueChange = cambiarNombre,
                    label = {
                        Text("Tu nombre")
                    },
                    singleLine = true,
                    isError = error,
                    supportingText = {
                        if (error) {
                            Text("Debes ingresar un nombre")
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                Button(
                    onClick = saludar,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Saludar")
                }

                if (mensaje.isNotEmpty()) {

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = mensaje,
                        color = VerdeOscuro,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                VerdeClaro,
                                RoundedCornerShape(12.dp)
                            )
                            .padding(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedButton(
            onClick = navegar,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Explorar realidad aumentada →")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Taller 01 · Android Nativo · 2026",
            fontSize = 12.sp,
            color = Gris
        )
    }
}

@Composable
fun PantallaInformacion(
    regresar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        TextButton(onClick = regresar) {
            Text("← Volver al inicio")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Realidad aumentada",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = VerdeOscuro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Conectando el mundo real con el digital.",
            fontSize = 15.sp,
            color = Gris
        )

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(
                id = R.drawable.android_ilustracion
            ),
            contentDescription = "Ilustración de realidad aumentada",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    VerdeClaro,
                    RoundedCornerShape(20.dp)
                )
        )

        Spacer(modifier = Modifier.height(20.dp))

        TarjetaInformativa(
            titulo = "¿Qué es ARCore?",
            descripcion = "Es una tecnología de Google que permite " +
                    "integrar objetos virtuales en el entorno real."
        )

        TarjetaInformativa(
            titulo = "¿Cómo funciona?",
            descripcion = "Utiliza la cámara y los sensores del " +
                    "dispositivo para reconocer superficies, " +
                    "seguir movimientos y colocar objetos virtuales."
        )

        TarjetaInformativa(
            titulo = "Tecnologías utilizadas",
            descripcion = "Kotlin, Jetpack Compose, Android SDK y Gradle."
        )

        TarjetaInformativa(
            titulo = "Aplicaciones empresariales",
            descripcion = "Permite visualizar muebles, productos " +
                    "y modelos tridimensionales antes de comprarlos."
        )

        Button(
            onClick = regresar,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Regresar al inicio")
        }
    }
}

@Composable
fun TarjetaInformativa(
    titulo: String,
    descripcion: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = titulo,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = VerdeOscuro
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = descripcion,
                fontSize = 14.sp,
                color = Gris,
                lineHeight = 21.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPrevia() {
    AplicacionNativa()
}
