package com.example.practica4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica4.ui.theme.Practica4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica4Theme {
                PantallaSeleccion()
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun PantallaSeleccion() {
    var expandido by remember {mutableStateOf(false) }
    var opcionSeleccionada by remember {mutableStateOf("Selecciona una opción")}
    val opciones = listOf("Opción A", "Opción B","Opción C")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
         //el menu va aqui
        ExposedDropdownMenuBox(
            expanded = expandido,
            onExpandedChange = {expandido = !expandido}
        ){
            //El campo de texto y el menu se agregan aqui
            OutlinedTextField(
                value = opcionSeleccionada,
                onValueChange = {},
                readOnly = true,
                label = {Text("Elige una opción")},
                trailingIcon = {ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)},
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expandido,
                onDismissRequest = {expandido = false}
            ){
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = {Text(opcion)},
                        onClick = {
                            opcionSeleccionada = opcion
                            expandido = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Seleccionaste: $opcionSeleccionada")
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewSeleccion() {
    Practica4Theme {
        PantallaSeleccion()
    }
}
