package com.example.practicas
import androidx.compose.foundation.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculadoraISR()
                }
            }
        }
    }
}

@Composable
fun CalculadoraISR() {
    var sueldo by remember { mutableStateOf("") }
    var isr by remember { mutableStateOf("") }
    var neto by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally


    ) {

        Row{
            Image(
                painter = painterResource(id = R.drawable.imagen_sat),
                contentDescription = null


            )

        }
        Spacer(modifier = Modifier.height(60.dp)) // pequeño margen arriba para separar del fondo

        OutlinedTextField(
            value = sueldo,
            onValueChange = { sueldo = it },
            label = { Text("Sueldo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val sueldoDouble = sueldo.toDoubleOrNull()
            if (sueldoDouble != null) {
                val calculoISR = sueldoDouble * 0.16
                val calculoNeto = sueldoDouble - calculoISR
                isr = "%.2f".format(calculoISR)
                neto = "%.2f".format(calculoNeto)
            } else {
                isr = "Error"
                neto = "Error"
            }
        }) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = isr,
            onValueChange = {},
            label = { Text("ISR") },
            readOnly = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = neto,
            onValueChange = {},
            label = { Text("Sueldo Neto") },
            readOnly = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
//Luis orozco