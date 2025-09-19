package com.example.practicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicas.ui.theme.PracticasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PracticasTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CalculadoraUI()
                }
            }
        }
    }
}

@Composable
fun CalculadoraUI() {
    var input by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    val botones = listOf(
        listOf("7", "8", "9", "÷"),
        listOf("4", "5", "6", "×"),
        listOf("1", "2", "3", "-"),
        listOf("C", "0", ".", "+")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(40.dp)) // espacio para cámara/notch

        // Pantalla
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = input,
                fontSize = 32.sp,
                maxLines = 1,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = resultado,
                fontSize = 20.sp,
                color = Color.Gray,
                maxLines = 1,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Botones
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (fila in botones) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (btn in fila) {
                        CalculatorButton(
                            text = btn,
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                        ) {
                            when (btn) {
                                "C" -> {
                                    input = ""
                                    resultado = ""
                                }
                                else -> {
                                    input += when (btn) {
                                        "+", "-", "×", "÷" -> " $btn "
                                        else -> btn
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                CalculatorButton(
                    text = "=",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    resultado = calcular(input)
                }
            }
        }
    }
}

// Función del botón f
@Composable
fun CalculatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(onClick = onClick, modifier = modifier) {

        if (text.length == 1) {
            Text(text = text, color = Color.Yellow)
            Text(text = "", color = Color.Yellow)
        } else {
            Text(text = text, color = Color.Yellow)
            Text(text = "", color = Color.Green)
        }
    }
}

// Función para cálculo simple
fun calcular(entrada: String): String {
    return try {
        val tokens = entrada.replace("×", "*").replace("÷", "/").split(" ")
        if (tokens.size < 3) return "Error"

        var resultado = tokens[0].toDoubleOrNull() ?: return "Error"
        var i = 1

        while (i < tokens.size) {
            val operador = tokens[i]
            val numero = tokens.getOrNull(i + 1)?.toDoubleOrNull() ?: return "Error"

            resultado = when (operador) {
                "+" -> resultado + numero
                "-" -> resultado - numero
                "*" -> resultado * numero
                "/" -> {
                    if (numero == 0.0) return "Error: División por 0"
                    resultado / numero
                }
                else -> return "Error"
            }
            i += 2
        }
        resultado.toString()
    } catch (_: Exception) {
        "Error"
    }

}
