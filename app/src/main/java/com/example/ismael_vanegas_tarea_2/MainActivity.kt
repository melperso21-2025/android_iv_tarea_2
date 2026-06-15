package com.example.ismael_vanegas_tarea_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import com.example.ismael_vanegas_tarea_2.ui.theme.Ismael_vanegas_tarea_2Theme

// MainActivity es el punto de entrada de la app en Android.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent define la interfaz de la app usando Jetpack Compose (sin XML).
        setContent {
            Ismael_vanegas_tarea_2Theme {
                TipCalculatorScreen()
            }
        }
    }
}

// Un Composable es una función que describe cómo se dibuja una parte de la interfaz.
@Composable
fun TipCalculatorScreen() {
    // remember guarda el estado entre recomposiciones de la pantalla.
    // mutableStateOf crea variables observables: cuando cambian, la UI se actualiza.
    val montoTexto = remember { mutableStateOf("") }
    val porcentajeTexto = remember { mutableStateOf("") }
    val propinaResultado = remember { mutableStateOf(0.0) }
    val totalResultado = remember { mutableStateOf(0.0) }
    val errorTexto = remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    fun calcularPropina() {
        // toDoubleOrNull evita fallos: devuelve null si el texto no es número válido.
        val monto = montoTexto.value.toDoubleOrNull()
        val porcentaje = porcentajeTexto.value.toDoubleOrNull()

        if (monto == null || porcentaje == null) {
            errorTexto.value = "Por favor ingresa números válidos."
            propinaResultado.value = 0.0
            totalResultado.value = 0.0
        } else if (monto < 0 || porcentaje < 0) {
            errorTexto.value = "Los valores no pueden ser negativos."
            propinaResultado.value = 0.0
            totalResultado.value = 0.0
        } else {
            // Fórmula solicitada: propina = monto * porcentaje / 100
            propinaResultado.value = monto * porcentaje / 100
            totalResultado.value = monto + propinaResultado.value
            errorTexto.value = ""
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        // Esta Column ocupa toda la pantalla y centra la tarjeta.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                // Column organiza los elementos en forma vertical, uno debajo del otro.
                Column(
                    modifier = Modifier
                        // Modifier.padding agrega espacio interno para que el contenido respire.
                        .padding(20.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Calculadora de Propinas",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    // Spacer crea separación visual entre componentes.
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Ingresa los datos y presiona Calcular",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Primer TextField: aquí se escribe el monto de la cuenta.
                    TextField(
                        value = montoTexto.value,
                        onValueChange = { montoTexto.value = it },
                        label = { Text("Monto de la cuenta") },
                        // singleLine evita que Enter agregue salto de linea dentro del campo.
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Segundo TextField: aquí se escribe el porcentaje de propina (ejemplo: 10 o 15).
                    TextField(
                        value = porcentajeTexto.value,
                        onValueChange = { porcentajeTexto.value = it },
                        label = { Text("Porcentaje de propina") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                calcularPropina()
                                focusManager.clearFocus()
                            }
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Button ejecuta la acción para calcular la propina al hacer clic.
                    Button(
                        onClick = {
                            calcularPropina()
                            focusManager.clearFocus()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Calcular propina")
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (errorTexto.value.isNotEmpty()) {
                        Text(
                            text = errorTexto.value,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else {
                        Text(
                            text = "Propina: $${"%.2f".format(propinaResultado.value)}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Total a pagar: $${"%.2f".format(totalResultado.value)}",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TipCalculatorPreview() {
    Ismael_vanegas_tarea_2Theme {
        TipCalculatorScreen()
    }
}