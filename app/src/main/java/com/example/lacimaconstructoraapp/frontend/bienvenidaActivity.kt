package com.example.lacimaconstructoraapp.frontend

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lacimaconstructoraapp.R
import com.example.lacimaconstructoraapp.ui.theme.LaCimaConstructoraAppTheme

class BienvenidaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nombre = intent.getStringExtra("nombre") ?: "usuario"
        val tipo = intent.getStringExtra("tipo") ?: "login"

        setContent {
            LaCimaConstructoraAppTheme {
                BienvenidaScreen(nombre, tipo)
            }
        }
    }
}

@Composable
fun BienvenidaScreen(nombre: String, tipo: String) {
    val context = LocalContext.current

    // Fondo degradado verde
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF006400), Color(0xFF00A86B))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Tarjeta blanca centrada
        Card(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_lacima),
                    contentDescription = "Logo Cima Constructora",
                    modifier = Modifier
                        .size(100.dp)
                        .padding(bottom = 16.dp),
                    contentScale = ContentScale.Fit
                )

                // Mensaje dinámico según tipo
                val mensaje = if (tipo == "registro") {
                    "¡Registro exitoso!"
                } else {
                    "¡Bienvenido!"
                }

                Text(
                    text = mensaje,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF006400),
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                val textoSecundario = if (tipo == "registro") {
                    "Gracias por registrarte, $nombre 😊"
                } else {
                    "Un gusto tenerte de nuevo con nosotros, $nombre 😊"
                }

                Text(
                    text = textoSecundario,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Botón Contestar encuesta
                Button(
                    onClick = {
                        Toast.makeText(
                            context,
                            "Próximamente estará habilitada esta encuesta.",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF008000)),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Contestar encuesta", color = Color.White, fontSize = 16.sp)
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Botón Cerrar sesión
                Button(
                    onClick = {
                        val intent = Intent(context, HomeActivity::class.java)
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD9534F)),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Cerrar sesión", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}