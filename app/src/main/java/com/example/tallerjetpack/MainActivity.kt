package com.example.tallerjetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DemoCompose()
        }
    }
}

// 6. Tema personalizado
@Composable
fun CustomTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme.copy(
            background = Color(0xFFF0EAE2)
        ),
        content = content
    )
}

// 1. TextoBienvenida()
@Composable
fun TextoBienvenida() {
    Text("Bienvenido a Jetpack Compose")
}

// 2. Texto con modificadores
@Composable
fun TextoModificado() {
    Text(
        text = "Explorando modificadores",
        modifier = Modifier
            .background(Color.LightGray)
            .padding(24.dp),
        fontSize = 20.sp
    )
}

// 3. Column con tres textos
@Composable
fun DatosPersonales() {
    Column {
        Text("Nombre", modifier = Modifier.padding(8.dp))
        Text("Edad", modifier = Modifier.padding(8.dp))
        Text("Ciudad", modifier = Modifier.padding(8.dp))
    }
}

// 4. Row con Spacer
@Composable
fun OpcionesMenu() {
    Row {
        Text("Inicio")
        Spacer(modifier = Modifier.width(16.dp))
        Text("Perfil")
        Spacer(modifier = Modifier.width(16.dp))
        Text("Configuración")
    }
}

// 5. Texto dentro de recuadro borde azul y esquinas redondeadas
@Composable
fun TextoEnRecuadro() {
    Box(
        modifier = Modifier
            .border(2.dp, Color.Blue, RoundedCornerShape(8.dp))
            .padding(8.dp)
    ) {
        Text("Texto en recuadro")
    }
}

// 7. Texto cursiva y tamaño 24.sp
@Composable
fun TextoCursiva() {
    Text(
        "Texto cursiva",
        style = TextStyle(
            fontStyle = FontStyle.Italic,
            fontSize = 24.sp
        )
    )
}



// 9. Imagen tamaño, circular y borde blanco
@Composable
fun ImagenAvatar() {
    Image(
        painter = painterResource(id = R.drawable.avatar),
        contentDescription = null,
        modifier = Modifier
            .size(150.dp)
            .clip(CircleShape)
            .border(4.dp, Color.White, CircleShape)
    )
}

// 10. Pantalla principal con imagen centrada, título grande y subtítulo cursiva
@Composable
fun PantallaPrincipal() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0EAE2))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ImagenAvatar()
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            "Título Grande",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Subtítulo en cursiva",
            style = TextStyle(
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp
            )
        )
    }
}

// Para probar todo junto, puedes usar este Composable en tu MainActivity.
@Composable
fun DemoCompose() {
    CustomTheme {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)) {
            TextoBienvenida()
            Spacer(modifier = Modifier.height(8.dp))
            TextoModificado()
            Spacer(modifier = Modifier.height(8.dp))
            DatosPersonales()
            Spacer(modifier = Modifier.height(8.dp))
            OpcionesMenu()
            Spacer(modifier = Modifier.height(8.dp))
            TextoEnRecuadro()
            Spacer(modifier = Modifier.height(8.dp))
            TextoCursiva()
            Spacer(modifier = Modifier.height(16.dp))
            PantallaPrincipal()
        }
    }
}
