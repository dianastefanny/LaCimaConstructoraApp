package com.example.lacimaconstructoraapp.frontend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.lacimaconstructoraapp.R
import com.example.lacimaconstructoraapp.ui.theme.*
import android.content.Intent
import androidx.compose.ui.platform.LocalContext

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LaCimaConstructoraAppTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    var selectedSection by remember { mutableStateOf<String?>(null) } // null = sin diálogo abierto

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 16.dp)
    ) {
        HeaderSection(onMenuClick = { section ->
            selectedSection = section
        })

        // Contenido principal (inicio)
        WelcomeSection()
        ServicesSection()

        Spacer(modifier = Modifier.weight(1f))
        FooterSection()
    }

    // Mostrar diálogos pequeños según la selección
    when (selectedSection) {
        "quienes" -> InfoDialogPequeno(
            title = "¿Quiénes somos?",
            text = "Somos una empresa dedicada a la construcción, remodelación y venta de viviendas, comprometida con la calidad, la innovación y la satisfacción de nuestros clientes.",
            onClose = { selectedSection = null }
        )
        "misionvision" -> InfoDialogPequeno(
            title = "Misión y Visión",
            text = "Misión: Ofrecer soluciones integrales en construcción con altos estándares de calidad.\n\nVisión: Ser reconocidos como una empresa líder en el sector de la construcción a nivel nacional.",
            onClose = { selectedSection = null }
        )
        "contacto" -> InfoDialogPequeno(
            title = "Contáctanos",
            text = "📍 San Juan del Cesar - La Guajira\n📞 3145676097\n✉️ Lacimaconstructora2025@gmail.com",
            onClose = { selectedSection = null }
        )
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    LaCimaConstructoraAppTheme {
        HomeScreen()
    }
}

@Composable
fun HeaderSection(onMenuClick: (String) -> Unit) {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.onBackground)
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_lacima),
            contentDescription = "Logo La Cima",
            modifier = Modifier
                .size(90.dp)
                .padding(bottom = 6.dp),
            contentScale = ContentScale.Fit
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
        ) {
            HeaderButton("¿Quiénes somos?") { onMenuClick("quienes") }
            HeaderButton("Misión/Visión") { onMenuClick("misionvision") }
            HeaderButton("Clientes") {
                context.startActivity(Intent(context, LoginActivity::class.java))
            }
            HeaderButton("Contáctano") { onMenuClick("contacto") }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(MaterialTheme.colorScheme.primary)
        )
    }
}

@Composable
fun HeaderButton(text: String, onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 4.dp)
        )
    }
}


// --- BIENVENIDA ---
@Composable
fun WelcomeSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "BIENVENIDOS",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Somos constructora LA CIMA dedicada a la fabricación de la casa de tus sueños",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

// --- SERVICIOS ---
@Composable
fun ServicesSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        ServiceCard(
            image = R.drawable.casa,
            title = "Viviendas",
            description = "Sueña en grande con la casa que tanto deseas. En Constructora La Cima somos tu mejor opción para ti y tu familia.",
            extraInfo = "Ofrecemos diseños modernos, materiales de alta calidad y acompañamiento personalizado durante todo el proceso de construcción."
        )
        ServiceCard(
            image = R.drawable.grua,
            title = "Proyectos",
            description = "Creamos obras y viviendas de alta calidad, centrando nuestras acciones en el bienestar de las personas.",
            extraInfo = "Gestionamos proyectos desde su planeación hasta la entrega final, garantizando eficiencia, cumplimiento y sostenibilidad."
        )
        ServiceCard(
            image = R.drawable.muneca,
            title = "Encuestas",
            description = "Queremos construir contigo el hogar ideal. Participa en nuestra encuesta interactiva.",
            extraInfo = "Tus respuestas nos ayudan a entender tus gustos y necesidades para diseñar espacios hechos especialmente para ti."
        )
    }
}


@Composable
fun ServiceCard(image: Int, title: String, description: String, extraInfo: String) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .width(120.dp)
            .background(MaterialTheme.colorScheme.secondary, shape = RoundedCornerShape(10.dp))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = image),
            contentDescription = title,
            modifier = Modifier.height(80.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp)
        )

        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 4.dp)
        )

        // Texto adicional cuando está expandido
        if (expanded) {
            Text(
                text = extraInfo,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(4.dp)
            )
        }

        Button(
            onClick = { expanded = !expanded },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            modifier = Modifier.padding(top = 6.dp)
        ) {
            Text(
                text = if (expanded) "Ver menos" else "Ver más",
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

// --- PIE DE PÁGINA ---
@Composable
fun FooterSection() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                    listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onBackground)
                )
            )
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Estamos en: San Juan del Cesar - La Guajira\n" +
                    "Dirección: Carrera 13 # 8-38\n" +
                    "Teléfonos: 3145676097\n" +
                    "Correo: Lacimaconstructora2025@gmail.com",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSecondary,
            textAlign = TextAlign.Center,
        )
        Text(
            text = "© LA CIMA CONSTRUCTORA",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 6.dp)
        )

    }
}

@Composable
fun InfoDialogPequeno(title: String, text: String, onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        confirmButton = {},
        title = {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(title, style = MaterialTheme.typography.titleLarge)
                TextButton(onClick = onClose) {
                    Text("❌", color = MaterialTheme.colorScheme.primary)
                }
            }
        },
        text = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
        },
        modifier = Modifier.width(280.dp) // tamaño más pequeño
    )
}